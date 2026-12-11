package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "SetmealDish 视图对象")
public class SetmealDishVO implements Serializable {

    @Schema(description = "主键ID")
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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}