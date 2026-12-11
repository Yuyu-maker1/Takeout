package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "DishFlavor 视图对象")
public class DishFlavorVO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "菜品")
    private Long dishId;
    @Schema(description = "口味名称")
    private String name;
    @Schema(description = "口味数据list")
    private String value;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}