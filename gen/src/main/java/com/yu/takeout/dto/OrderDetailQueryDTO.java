package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "OrderDetail 查询条件")
public class OrderDetailQueryDTO implements Serializable {

    @Schema(description = "页码", example = "1")
    private Integer pageNumber = 1;

    @Schema(description = "每页条数", example = "10")
    private Integer pageSize = 10;

    @Schema(description = "排序字段，如 create_time desc")
    private String orderBy;

    @Schema(description = "关键字模糊查询")
    private String keyword;

    @Schema(description = "名字")
    private String name;
    @Schema(description = "图片")
    private String image;
    @Schema(description = "订单id")
    private Long orderId;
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