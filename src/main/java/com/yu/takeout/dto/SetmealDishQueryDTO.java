package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "SetmealDish 查询条件")
public class SetmealDishQueryDTO implements Serializable {

    @Schema(description = "页码", example = "1")
    private Integer pageNumber = 1;

    @Schema(description = "每页条数", example = "10")
    private Integer pageSize = 10;

    @Schema(description = "排序字段，如 create_time desc")
    private String orderBy;

    @Schema(description = "关键字模糊查询")
    private String keyword;

    @Schema(description = "套餐id ")
    private String setmealId;
    @Schema(description = "菜品id")
    private String dishId;
    @Schema(description = "菜品名称 （冗余字段）")
    private String name;
    @Schema(description = "菜品原价（冗余字段）")
    private java.math.BigDecimal price;
    @Schema(description = "份数")
    private Integer copies;
    @Schema(description = "排序")
    private Integer sort;
}