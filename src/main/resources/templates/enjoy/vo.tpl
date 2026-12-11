package #(basePackage).vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "#(entityName) 视图对象")
public class #(entityName)VO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    #for(c : columns)
    @Schema(description = "#(c.comment ?? c.name)")
    private #(c.type) #(c.prop);
    #end

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}