package ${ctx.packageName}.modules.${ctx.moduleName}.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import ${ctx.packageName}.modules.${ctx.moduleName}.entity.${ctx.className};
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ${ctx.className}Mapper extends BaseMapper<${ctx.className}> {
}
