package com.example.lowcode.modules.generator.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.lowcode.common.constant.CommonConstants;
import com.example.lowcode.common.exception.BusinessException;
import com.example.lowcode.common.result.ResultCode;
import com.example.lowcode.modules.generator.config.GeneratorExportProperties;
import com.example.lowcode.modules.generator.constant.GeneratorConstants;
import com.example.lowcode.modules.generator.model.GeneratorContext;
import com.example.lowcode.modules.generator.model.GeneratorFieldModel;
import com.example.lowcode.modules.generator.service.CodeGeneratorService;
import com.example.lowcode.modules.generator.vo.ExportResultVO;
import com.example.lowcode.modules.generator.vo.GeneratedFileVO;
import com.example.lowcode.modules.generator.vo.GeneratorPreviewVO;
import com.example.lowcode.modules.generator.vo.PublishRecordVO;
import com.example.lowcode.modules.lowcode.entity.LcApp;
import com.example.lowcode.modules.lowcode.entity.LcField;
import com.example.lowcode.modules.lowcode.entity.LcPublishRecord;
import com.example.lowcode.modules.lowcode.entity.LcTable;
import com.example.lowcode.modules.lowcode.mapper.LcAppMapper;
import com.example.lowcode.modules.lowcode.mapper.LcFieldMapper;
import com.example.lowcode.modules.lowcode.mapper.LcPublishRecordMapper;
import com.example.lowcode.modules.lowcode.mapper.LcTableMapper;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CodeGeneratorServiceImpl implements CodeGeneratorService {

    private final LcAppMapper lcAppMapper;
    private final LcTableMapper lcTableMapper;
    private final LcFieldMapper lcFieldMapper;
    private final LcPublishRecordMapper lcPublishRecordMapper;
    private final Configuration freeMarkerConfiguration;
    private final GeneratorExportProperties generatorExportProperties;

    public CodeGeneratorServiceImpl(LcAppMapper lcAppMapper,
                                    LcTableMapper lcTableMapper,
                                    LcFieldMapper lcFieldMapper,
                                    LcPublishRecordMapper lcPublishRecordMapper,
                                    Configuration freeMarkerConfiguration,
                                    GeneratorExportProperties generatorExportProperties) {
        this.lcAppMapper = lcAppMapper;
        this.lcTableMapper = lcTableMapper;
        this.lcFieldMapper = lcFieldMapper;
        this.lcPublishRecordMapper = lcPublishRecordMapper;
        this.freeMarkerConfiguration = freeMarkerConfiguration;
        this.generatorExportProperties = generatorExportProperties;
    }

    @Override
    public GeneratorPreviewVO preview(Long tableId) {
        LcTable table = getTable(tableId);
        LcApp app = getApp(table.getAppId());
        List<LcField> fields = getFields(tableId);
        GeneratorContext context = buildContext(app, table, fields);
        return GeneratorPreviewVO.builder()
                .tableId(table.getId())
                .tableName(table.getTableName())
                .className(table.getClassName())
                .createTableSql(buildCreateTableSql(table, fields))
                .backendFiles(buildBackendFiles(context))
                .frontendFiles(buildFrontendFiles(context))
                .build();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ExportResultVO exportToBusinessSystem(Long tableId) {
        LcTable table = getTable(tableId);
        LcApp app = getApp(table.getAppId());
        List<LcField> fields = getFields(tableId);
        GeneratorContext context = buildContext(app, table, fields);

        String sqlContent = buildCreateTableSql(table, fields);
        List<GeneratedFileVO> backendFiles = buildBackendFiles(context);
        List<GeneratedFileVO> frontendFiles = buildFrontendFiles(context);

        String sqlFile = writeSqlFile(table.getTableName(), sqlContent);
        List<String> backendPaths = writeGeneratedFiles(generatorExportProperties.getBackendProjectRoot(), backendFiles);
        List<String> frontendPaths = writeGeneratedFiles(generatorExportProperties.getFrontendProjectRoot(), frontendFiles);

        LcPublishRecord record = new LcPublishRecord();
        record.setTableId(tableId);
        record.setPublishVersion(buildPublishVersion());
        record.setArtifactType("SOURCE_EXPORT");
        record.setTargetSystem("business-system");
        record.setPublishStatus(1);
        record.setArtifactPath(sqlFile);
        record.setCreateTime(LocalDateTime.now());
        lcPublishRecordMapper.insert(record);

        return ExportResultVO.builder()
                .tableId(tableId)
                .tableName(table.getTableName())
                .sqlFile(sqlFile)
                .backendFiles(backendPaths)
                .frontendFiles(frontendPaths)
                .build();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PublishRecordVO publish(Long tableId, String artifactType) {
        LcTable table = getTable(tableId);
        getApp(table.getAppId());
        getFields(tableId);

        LcPublishRecord record = new LcPublishRecord();
        record.setTableId(tableId);
        record.setPublishVersion(buildPublishVersion());
        record.setArtifactType(artifactType);
        record.setTargetSystem("business-system");
        record.setPublishStatus(1);
        record.setArtifactPath(buildArtifactPath(table, artifactType, record.getPublishVersion()));
        record.setCreateTime(LocalDateTime.now());
        lcPublishRecordMapper.insert(record);
        return toPublishRecordVO(record);
    }

    @Override
    public List<PublishRecordVO> listPublishRecords(Long tableId) {
        LambdaQueryWrapper<LcPublishRecord> queryWrapper = new LambdaQueryWrapper<LcPublishRecord>()
                .orderByDesc(LcPublishRecord::getId);
        if (tableId != null) {
            queryWrapper.eq(LcPublishRecord::getTableId, tableId);
        }
        return lcPublishRecordMapper.selectList(queryWrapper).stream()
                .map(this::toPublishRecordVO)
                .collect(Collectors.toList());
    }

    private LcTable getTable(Long tableId) {
        LcTable table = lcTableMapper.selectOne(new LambdaQueryWrapper<LcTable>()
                .eq(LcTable::getId, tableId)
                .eq(LcTable::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (table == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "数据表不存在");
        }
        return table;
    }

    private LcApp getApp(Long appId) {
        LcApp app = lcAppMapper.selectOne(new LambdaQueryWrapper<LcApp>()
                .eq(LcApp::getId, appId)
                .eq(LcApp::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (app == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "所属应用不存在");
        }
        return app;
    }

    private List<LcField> getFields(Long tableId) {
        List<LcField> fields = lcFieldMapper.selectList(new LambdaQueryWrapper<LcField>()
                .eq(LcField::getTableId, tableId)
                .eq(LcField::getDeleted, CommonConstants.DELETED_NO)
                .orderByAsc(LcField::getSortNo)
                .orderByAsc(LcField::getId));
        if (fields.isEmpty()) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前数据表未配置字段");
        }
        return fields;
    }

    private GeneratorContext buildContext(LcApp app, LcTable table, List<LcField> fields) {
        return GeneratorContext.builder()
                .app(app)
                .table(table)
                .fields(buildFieldModels(fields))
                .packageName(app.getPackageBase())
                .moduleName(app.getModuleName())
                .className(table.getClassName())
                .instanceName(lowerFirst(table.getClassName()))
                .requestMapping("/" + app.getModuleName() + "/" + table.getBusinessName())
                .author(StringUtils.defaultIfBlank(app.getAuthor(), "codex"))
                .build();
    }

    private String buildCreateTableSql(LcTable table, List<LcField> fields) {
        List<String> columnDefs = new ArrayList<String>();
        List<String> uniqueKeys = new ArrayList<String>();
        List<String> normalKeys = new ArrayList<String>();
        String primaryKey = null;
        for (LcField field : fields) {
            columnDefs.add(buildColumnDefinition(field));
            if (Integer.valueOf(1).equals(field.getIsPk())) {
                primaryKey = field.getColumnName();
            } else if (Integer.valueOf(1).equals(field.getIsUnique())) {
                uniqueKeys.add("    UNIQUE KEY uk_" + table.getTableName() + "_" + field.getColumnName() + " (" + field.getColumnName() + ")");
            }
            if (Integer.valueOf(1).equals(field.getIsQuery()) || Integer.valueOf(1).equals(field.getIsList())) {
                normalKeys.add("    KEY idx_" + table.getTableName() + "_" + field.getColumnName() + " (" + field.getColumnName() + ")");
            }
        }
        if (primaryKey == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "未找到主键字段，无法生成SQL");
        }

        StringBuilder builder = new StringBuilder();
        builder.append("CREATE TABLE ").append(table.getTableName()).append(" (\n");
        builder.append(String.join(",\n", columnDefs));
        builder.append(",\n    PRIMARY KEY (").append(primaryKey).append(")");
        if (!uniqueKeys.isEmpty()) {
            builder.append(",\n").append(String.join(",\n", uniqueKeys));
        }
        if (!normalKeys.isEmpty()) {
            builder.append(",\n").append(String.join(",\n", deduplicate(normalKeys)));
        }
        builder.append("\n) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='")
                .append(table.getTableComment())
                .append("';");
        return builder.toString();
    }

    private String buildColumnDefinition(LcField field) {
        StringBuilder builder = new StringBuilder();
        builder.append("    ").append(field.getColumnName()).append(" ").append(resolveDbType(field));
        if (Integer.valueOf(1).equals(field.getIsRequired()) || Integer.valueOf(1).equals(field.getIsPk())) {
            builder.append(" NOT NULL");
        } else {
            builder.append(" DEFAULT NULL");
        }
        if (Integer.valueOf(1).equals(field.getIsPk()) && "bigint".equalsIgnoreCase(field.getDbType())) {
            builder.append(" AUTO_INCREMENT");
        }
        builder.append(" COMMENT '").append(field.getColumnComment()).append("'");
        return builder.toString();
    }

    private String resolveDbType(LcField field) {
        String dbType = StringUtils.lowerCase(field.getDbType(), Locale.ENGLISH);
        if ("varchar".equals(dbType)) {
            return "varchar(" + defaultLength(field.getColumnLength(), 255) + ")";
        }
        if ("char".equals(dbType)) {
            return "char(" + defaultLength(field.getColumnLength(), 1) + ")";
        }
        if ("decimal".equals(dbType)) {
            int length = defaultLength(field.getColumnLength(), 10);
            int scale = defaultLength(field.getColumnScale(), 2);
            return "decimal(" + length + "," + scale + ")";
        }
        if ("bigint".equals(dbType) || "int".equals(dbType) || "tinyint".equals(dbType) || "datetime".equals(dbType) || "date".equals(dbType) || "text".equals(dbType)) {
            return dbType;
        }
        return field.getDbType();
    }

    private List<GeneratedFileVO> buildBackendFiles(GeneratorContext context) {
        List<GeneratedFileVO> files = new ArrayList<GeneratedFileVO>();
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_ENTITY,
                context.getClassName() + ".java",
                buildJavaPath(context, "entity")));
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_MAPPER,
                context.getClassName() + "Mapper.java",
                buildJavaPath(context, "mapper")));
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_SERVICE,
                context.getClassName() + "Service.java",
                buildJavaPath(context, "service")));
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_SERVICE_IMPL,
                context.getClassName() + "ServiceImpl.java",
                buildJavaPath(context, "service.impl")));
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_CONTROLLER,
                context.getClassName() + "Controller.java",
                buildJavaPath(context, "controller")));
        return files;
    }

    private List<GeneratedFileVO> buildFrontendFiles(GeneratorContext context) {
        List<GeneratedFileVO> files = new ArrayList<GeneratedFileVO>();
        String basePath = "src/views/generated/" + context.getTable().getBusinessName() + "/";
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_API,
                context.getTable().getBusinessName() + ".ts",
                "src/api/generated/"));
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_VIEW_LIST,
                "index.vue",
                basePath));
        files.add(buildFile(context, GeneratorConstants.TEMPLATE_VIEW_FORM,
                "form.vue",
                basePath));
        return files;
    }

    private GeneratedFileVO buildFile(GeneratorContext context, String templateName, String fileName, String filePath) {
        Map<String, Object> model = new HashMap<String, Object>();
        model.put("ctx", context);
        model.put("imports", collectEntityImports(context.getFields()));
        model.put("pkField", findPrimaryKeyField(context.getFields()));
        try {
            Template template = freeMarkerConfiguration.getTemplate(templateName);
            String content = FreeMarkerTemplateUtils.processTemplateIntoString(template, model);
            return GeneratedFileVO.builder()
                    .fileName(fileName)
                    .filePath(filePath)
                    .content(content)
                    .build();
        } catch (IOException ex) {
            throw new BusinessException(ResultCode.SYSTEM_ERROR, "模板读取失败: " + templateName);
        } catch (TemplateException ex) {
            throw new BusinessException(ResultCode.SYSTEM_ERROR, "模板渲染失败: " + templateName);
        }
    }

    private List<String> collectEntityImports(List<GeneratorFieldModel> fields) {
        return fields.stream()
                .map(GeneratorFieldModel::getJavaType)
                .filter(type -> "LocalDateTime".equals(type) || "BigDecimal".equals(type) || "LocalDate".equals(type))
                .distinct()
                .collect(Collectors.toList());
    }

    private GeneratorFieldModel findPrimaryKeyField(List<GeneratorFieldModel> fields) {
        return fields.stream()
                .filter(item -> Integer.valueOf(1).equals(item.getIsPk()))
                .findFirst()
                .orElseThrow(() -> new BusinessException(ResultCode.BAD_REQUEST, "主键字段不存在"));
    }

    private List<GeneratorFieldModel> buildFieldModels(List<LcField> fields) {
        return fields.stream().map(field -> GeneratorFieldModel.builder()
                .columnName(field.getColumnName())
                .columnComment(field.getColumnComment())
                .javaType(field.getJavaType())
                .dbType(field.getDbType())
                .isPk(field.getIsPk())
                .javaFieldName(toCamelCase(field.getColumnName()))
                .build()).collect(Collectors.toList());
    }

    private String buildJavaPath(GeneratorContext context, String subPackage) {
        return "src/main/java/" + context.getPackageName().replace('.', '/') + "/modules/"
                + context.getModuleName() + "/" + subPackage.replace('.', '/') + "/";
    }

    private String buildPublishVersion() {
        return DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
    }

    private String buildArtifactPath(LcTable table, String artifactType, String version) {
        return "publish/" + table.getTableName() + "/" + artifactType + "/" + version;
    }

    private String writeSqlFile(String tableName, String content) {
        Path sqlDir = Paths.get(generatorExportProperties.getSqlOutputRoot());
        Path outputFile = sqlDir.resolve(tableName + ".sql");
        writeFile(outputFile, content + System.lineSeparator());
        return outputFile.toString().replace('\\', '/');
    }

    private List<String> writeGeneratedFiles(String root, List<GeneratedFileVO> files) {
        List<String> writtenFiles = new ArrayList<String>();
        for (GeneratedFileVO file : files) {
            Path outputFile = Paths.get(root).resolve(file.getFilePath()).resolve(file.getFileName());
            writeFile(outputFile, file.getContent());
            writtenFiles.add(outputFile.toString().replace('\\', '/'));
        }
        return writtenFiles;
    }

    private void writeFile(Path outputFile, String content) {
        try {
            Files.createDirectories(outputFile.getParent());
            if (Files.exists(outputFile) && !Boolean.TRUE.equals(generatorExportProperties.getOverwrite())) {
                throw new BusinessException(ResultCode.BAD_REQUEST, "文件已存在且未允许覆盖: " + outputFile);
            }
            Files.write(outputFile, content.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ex) {
            throw new BusinessException(ResultCode.SYSTEM_ERROR, "文件导出失败: " + outputFile);
        }
    }

    private PublishRecordVO toPublishRecordVO(LcPublishRecord record) {
        return PublishRecordVO.builder()
                .id(record.getId())
                .tableId(record.getTableId())
                .publishVersion(record.getPublishVersion())
                .artifactType(record.getArtifactType())
                .targetSystem(record.getTargetSystem())
                .publishStatus(record.getPublishStatus())
                .artifactPath(record.getArtifactPath())
                .createTime(record.getCreateTime() == null ? null : record.getCreateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                .build();
    }

    private int defaultLength(Integer length, int defaultValue) {
        return length == null || length <= 0 ? defaultValue : length;
    }

    private String lowerFirst(String value) {
        if (StringUtils.isBlank(value)) {
            return value;
        }
        return Character.toLowerCase(value.charAt(0)) + value.substring(1);
    }

    private String toCamelCase(String value) {
        if (StringUtils.isBlank(value)) {
            return value;
        }
        String[] parts = value.toLowerCase(Locale.ENGLISH).split("_");
        StringBuilder builder = new StringBuilder(parts[0]);
        for (int i = 1; i < parts.length; i++) {
            builder.append(Character.toUpperCase(parts[i].charAt(0))).append(parts[i].substring(1));
        }
        return builder.toString();
    }

    private List<String> deduplicate(List<String> values) {
        return values.stream().distinct().collect(Collectors.toList());
    }
}
