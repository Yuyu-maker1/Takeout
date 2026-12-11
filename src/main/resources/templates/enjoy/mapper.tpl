package #(packageConfig.mapperPackage);

import com.mybatisflex.core.BaseMapper;
import #(packageConfig.entityPackage).#(table.buildEntityClassName());
import org.apache.ibatis.annotations.Mapper;

#if(javadocConfig.author != null && javadocConfig.author != "")
/**
 * #(table.comment ?? table.name) Mapper
 * @author #(javadocConfig.author)
 * @since #(javadocConfig.since ?? "")
 */
#end
@Mapper
public interface #(table.buildMapperClassName()) extends BaseMapper<#(table.buildEntityClassName())> {

}