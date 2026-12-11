package com.yu.takeout.entity;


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
  * 菜品口味关系表
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "菜品口味关系表")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "dish_flavor", comment = "菜品口味关系表", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class DishFlavor extends BaseEntity implements Serializable {

@Column("dish_id")
@Schema(description = "菜品")
private Long dishId;

@Column("name")
@Schema(description = "口味名称")
private String name;

@Column("value")
@Schema(description = "口味数据list")
private String value;

}