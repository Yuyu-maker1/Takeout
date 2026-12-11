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
  * 菜品及套餐分类
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "菜品及套餐分类")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "category", comment = "菜品及套餐分类", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class Category extends BaseEntity implements Serializable {

@Column("type")
@Schema(description = "类型   1 菜品分类 2 套餐分类")
private Integer type;

@Column("name")
@Schema(description = "分类名称")
private String name;

@Column("sort")
@Schema(description = "顺序")
private Integer sort;

}