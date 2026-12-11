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
  * 套餐菜品关系
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "套餐菜品关系")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "setmeal_dish", comment = "套餐菜品关系", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class SetmealDish extends BaseEntity implements Serializable {

@Column("setmeal_id")
@Schema(description = "套餐id ")
private String setmealId;

@Column("dish_id")
@Schema(description = "菜品id")
private String dishId;

@Column("name")
@Schema(description = "菜品名称 （冗余字段）")
private String name;

@Column("price")
@Schema(description = "菜品原价（冗余字段）")
private BigDecimal price;

@Column("copies")
@Schema(description = "份数")
private Integer copies;

@Column("sort")
@Schema(description = "排序")
private Integer sort;

}