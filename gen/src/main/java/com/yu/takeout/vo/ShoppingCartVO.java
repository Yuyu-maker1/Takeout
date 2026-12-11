package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "ShoppingCart 视图对象")
public class ShoppingCartVO implements Serializable {

    @Schema(description = "主键ID")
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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}