package com.yu.takeout.entity;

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
  * 订单明细表
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "订单明细表")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "order_detail", comment = "订单明细表", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class OrderDetail extends BaseEntity implements Serializable {

@Column("name")
@Schema(description = "名字")
private String name;

@Column("image")
@Schema(description = "图片")
private String image;

@Column("order_id")
@Schema(description = "订单id")
private Long orderId;

@Column("dish_id")
@Schema(description = "菜品id")
private Long dishId;

@Column("setmeal_id")
@Schema(description = "套餐id")
private Long setmealId;

@Column("dish_flavor")
@Schema(description = "口味")
private String dishFlavor;

@Column("number")
@Schema(description = "数量")
private Integer number;

@Column("amount")
@Schema(description = "金额")
private BigDecimal amount;

}