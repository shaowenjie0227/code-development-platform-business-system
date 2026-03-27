package ${ctx.packageName}.modules.${ctx.moduleName}.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import ${ctx.packageName}.modules.${ctx.moduleName}.entity.${ctx.className};
import ${ctx.packageName}.modules.${ctx.moduleName}.mapper.${ctx.className}Mapper;
import ${ctx.packageName}.modules.${ctx.moduleName}.service.${ctx.className}Service;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ${ctx.className}ServiceImpl implements ${ctx.className}Service {

    private final ${ctx.className}Mapper ${ctx.instanceName}Mapper;

    public ${ctx.className}ServiceImpl(${ctx.className}Mapper ${ctx.instanceName}Mapper) {
        this.${ctx.instanceName}Mapper = ${ctx.instanceName}Mapper;
    }

    @Override
    public List<${ctx.className}> list() {
        return ${ctx.instanceName}Mapper.selectList(new LambdaQueryWrapper<${ctx.className}>());
    }

    @Override
    public ${ctx.className} getById(${pkField.javaType} ${pkField.javaFieldName}) {
        return ${ctx.instanceName}Mapper.selectById(${pkField.javaFieldName});
    }
}
