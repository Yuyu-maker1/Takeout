package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "Orders 视图对象")
public class OrdersVO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}