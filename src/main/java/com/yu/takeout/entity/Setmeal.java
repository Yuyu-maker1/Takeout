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
  * 套餐
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "套餐")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "setmeal", comment = "套餐", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class Setmeal extends BaseEntity implements Serializable {

@Column("category_id")
@Schema(description = "菜品分类id")
private Long categoryId;

@Column("name")
@Schema(description = "套餐名称")
private String name;

@Column("price")
@Schema(description = "套餐价格")
private BigDecimal price;

@Column("status")
@Schema(description = "状态 0:停用 1:启用")
private Integer status;

@Column("code")
@Schema(description = "编码")
private String code;

@Column("description")
@Schema(description = "描述信息")
private String description;

@Column("image")
@Schema(description = "图片")
private String image;

}