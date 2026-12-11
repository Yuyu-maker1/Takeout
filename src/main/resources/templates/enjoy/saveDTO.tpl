package #(basePackage).dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "#(entityName) 新增请求")
public class #(entityName)SaveDTO implements Serializable {

    #for(c : columns)
    @Schema(description = "#(c.comment ?? c.name)")
    private #(c.type) #(c.prop);
    #end
}