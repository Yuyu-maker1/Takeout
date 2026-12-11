package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "Orders 查询条件")
public class OrdersQueryDTO implements Serializable {

    @Schema(description = "页码", example = "1")
    private Integer pageNumber = 1;

    @Schema(description = "每页条数", example = "10")
    private Integer pageSize = 10;

    @Schema(description = "排序字段，如 create_time desc")
    private String orderBy;

    @Schema(description = "关键字模糊查询")
    private String keyword;

    @Schema(description = "订单号")
    private String number;
    @Schema(description = "订单状态 1待付款，2待派送，3已派送，4已完成，5已取消")
    private Integer status;
    @Schema(description = "下单用户")
    private Long userId;
    @Schema(description = "地址id")
    private Long addressBookId;
    @Schema(description = "下单时间")
    private java.time.LocalDateTime orderTime;
    @Schema(description = "结账时间")
    private java.time.LocalDateTime checkoutTime;
    @Schema(description = "支付方式 1微信,2支付宝")
    private Integer payMethod;
    @Schema(description = "实收金额")
    private java.math.BigDecimal amount;
    @Schema(description = "备注")
    private String remark;
    @Schema(description = "")
    private String phone;
    @Schema(description = "")
    private String address;
    @Schema(description = "")
    private String userName;
    @Schema(description = "")
    private String consignee;
}