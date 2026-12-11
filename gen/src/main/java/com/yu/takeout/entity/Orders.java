package com.yu.takeout.entity;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.annotation.Column;
import com.yu.takeout.common.listener.CreateOrUpdateListener;
import com.yu.takeout.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.io.Serializable;

/**
  * 订单表
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "订单表")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "orders", comment = "订单表", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class Orders extends BaseEntity implements Serializable {

@Column("number")
@Schema(description = "订单号")
private String number;

@Column("status")
@Schema(description = "订单状态 1待付款，2待派送，3已派送，4已完成，5已取消")
private Integer status;

@Column("user_id")
@Schema(description = "下单用户")
private Long userId;

@Column("address_book_id")
@Schema(description = "地址id")
private Long addressBookId;

@Column("order_time")
@Schema(description = "下单时间")
private LocalDateTime orderTime;

@Column("checkout_time")
@Schema(description = "结账时间")
private LocalDateTime checkoutTime;

@Column("pay_method")
@Schema(description = "支付方式 1微信,2支付宝")
private Integer payMethod;

@Column("amount")
@Schema(description = "实收金额")
private BigDecimal amount;

@Column("remark")
@Schema(description = "备注")
private String remark;

@Column("phone")
@Schema(description = "")
private String phone;

@Column("address")
@Schema(description = "")
private String address;

@Column("user_name")
@Schema(description = "")
private String userName;

@Column("consignee")
@Schema(description = "")
private String consignee;

}