package ${ctx.packageName}.modules.${ctx.moduleName}.service;

import ${ctx.packageName}.modules.${ctx.moduleName}.entity.${ctx.className};

import java.util.List;

public interface ${ctx.className}Service {

    List<${ctx.className}> list();

    ${ctx.className} getById(${pkField.javaType} ${pkField.javaFieldName});
}
