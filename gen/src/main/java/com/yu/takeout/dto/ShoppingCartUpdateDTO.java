package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "ShoppingCart 修改请求")
public class ShoppingCartUpdateDTO implements Serializable {

    @Schema(description = "主键ID", required = true)
    private Long id;

    @Schema(description = "名称")
    private String name;
    @Schema(description = "图片")
    private String image;
    @Schema(description = "主键")
    private Long userId;
    @Schema(description = "菜品id")
    private Long dishId;
    @Schema(description = "套餐id")
    private Long setmealId;
    @Schema(description = "口味")
    private String dishFlavor;
    @Schema(description = "数量")
    private Integer number;
    @Schema(description = "金额")
    private java.math.BigDecimal amount;
}