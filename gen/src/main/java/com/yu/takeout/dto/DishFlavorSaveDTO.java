package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "DishFlavor 新增请求")
public class DishFlavorSaveDTO implements Serializable {

    @Schema(description = "菜品")
    private Long dishId;
    @Schema(description = "口味名称")
    private String name;
    @Schema(description = "口味数据list")
    private String value;
}