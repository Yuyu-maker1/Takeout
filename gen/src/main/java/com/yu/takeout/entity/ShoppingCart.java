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
  * 购物车
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "购物车")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "shopping_cart", comment = "购物车", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class ShoppingCart extends BaseEntity implements Serializable {

@Column("name")
@Schema(description = "名称")
private String name;

@Column("image")
@Schema(description = "图片")
private String image;

@Column("user_id")
@Schema(description = "主键")
private Long userId;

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