package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "DishFlavor 查询条件")
public class DishFlavorQueryDTO implements Serializable {

    @Schema(description = "页码", example = "1")
    private Integer pageNumber = 1;

    @Schema(description = "每页条数", example = "10")
    private Integer pageSize = 10;

    @Schema(description = "排序字段，如 create_time desc")
    private String orderBy;

    @Schema(description = "关键字模糊查询")
    private String keyword;

    @Schema(description = "菜品")
    private Long dishId;
    @Schema(description = "口味名称")
    private String name;
    @Schema(description = "口味数据list")
    private String value;
}