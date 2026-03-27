package ${ctx.packageName}.modules.${ctx.moduleName}.controller;

import ${ctx.packageName}.modules.${ctx.moduleName}.entity.${ctx.className};
import ${ctx.packageName}.modules.${ctx.moduleName}.service.${ctx.className}Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("${ctx.requestMapping}")
public class ${ctx.className}Controller {

    private final ${ctx.className}Service ${ctx.instanceName}Service;

    public ${ctx.className}Controller(${ctx.className}Service ${ctx.instanceName}Service) {
        this.${ctx.instanceName}Service = ${ctx.instanceName}Service;
    }

    @GetMapping("/list")
    public List<${ctx.className}> list() {
        return ${ctx.instanceName}Service.list();
    }

    @GetMapping("/{id}")
    public ${ctx.className} detail(@PathVariable ${pkField.javaType} id) {
        return ${ctx.instanceName}Service.getById(id);
    }
}
