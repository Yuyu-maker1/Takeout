package #(basePackage).dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "#(entityName) 修改请求")
public class #(entityName)UpdateDTO implements Serializable {

    @Schema(description = "主键ID", required = true)
    private Long id;

    #for(c : columns)
    @Schema(description = "#(c.comment ?? c.name)")
    private #(c.type) #(c.prop);
    #end
}