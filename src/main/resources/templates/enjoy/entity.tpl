package #(packageConfig.entityPackage);

#set(imported = "")
#for(col : table.columns)
#if(col.propertyType != null
&& col.propertyType.indexOf('.') > 0
&& !col.propertyType.startsWith("java.lang.")
&& !col.propertyType.startsWith("java.io.")
&& !imported.contains(col.propertyType + ";"))
import #(col.propertyType);
#set(imported = imported + col.propertyType + ";")
#end
#end

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.annotation.Column;
import #(packageConfig.basePackage).common.listener.CreateOrUpdateListener;
import #(packageConfig.basePackage).common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
#if(entityConfig.withLombok)
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
#end
import java.io.Serializable;

#if(javadocConfig.author != null && javadocConfig.author != "")
/**
  * #(table.comment ?? table.name)
  * @author #(javadocConfig.author)
  * @since #(javadocConfig.since ?? "")
  */
#end
@Schema(description = "#(table.comment ?? table.name)")
#if(entityConfig.withLombok)
@Data
@NoArgsConstructor
@AllArgsConstructor
#end
@Table(value = "#(table.name)", comment = "#(table.comment ?? table.name)", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class #(table.buildEntityClassName()) extends BaseEntity implements Serializable {

#for(col : table.columns)
#if(col.name != "id"
&& col.name != "create_time" && col.name != "update_time"
&& col.name != "create_user" && col.name != "update_user"
&& col.name != "is_deleted" && col.name != "version"
&& col.name != "tenant_id")
#if(col.isPrimaryKey())
@Id(keyType = KeyType.Generator, value = "snowflake")
#end
@Column("#(col.name)")
@Schema(description = "#(col.comment ?? col.name)")
private #(col.propertyType.substring(col.propertyType.lastIndexOf('.') + 1)) #(col.buildPropertyName());

#end
#end
}