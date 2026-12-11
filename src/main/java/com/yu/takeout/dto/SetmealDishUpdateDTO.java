package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "SetmealDish 修改请求")
public class SetmealDishUpdateDTO implements Serializable {

    @Schema(description = "主键ID", required = true)
    private Long id;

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