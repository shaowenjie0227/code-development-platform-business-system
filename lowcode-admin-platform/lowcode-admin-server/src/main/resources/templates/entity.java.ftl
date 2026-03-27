package ${ctx.packageName}.modules.${ctx.moduleName}.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
<#list imports as item>
<#if item == "LocalDateTime">
import java.time.LocalDateTime;
</#if>
<#if item == "LocalDate">
import java.time.LocalDate;
</#if>
<#if item == "BigDecimal">
import java.math.BigDecimal;
</#if>
</#list>
import lombok.Data;

@Data
@TableName("${ctx.table.tableName}")
public class ${ctx.className} {

<#list ctx.fields as field>
    <#if field.isPk == 1>
    @TableId(type = IdType.AUTO)
    </#if>
    private ${field.javaType} ${field.javaFieldName};
</#list>
}
