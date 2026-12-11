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
  * 菜品管理
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "菜品管理")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "dish", comment = "菜品管理", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class Dish extends BaseEntity implements Serializable {

@Column("name")
@Schema(description = "菜品名称")
private String name;

@Column("category_id")
@Schema(description = "菜品分类id")
private Long categoryId;

@Column("price")
@Schema(description = "菜品价格")
private BigDecimal price;

@Column("code")
@Schema(description = "商品码")
private String code;

@Column("image")
@Schema(description = "图片")
private String image;

@Column("description")
@Schema(description = "描述信息")
private String description;

@Column("status")
@Schema(description = "0 停售 1 起售")
private Integer status;

@Column("sort")
@Schema(description = "顺序")
private Integer sort;

}