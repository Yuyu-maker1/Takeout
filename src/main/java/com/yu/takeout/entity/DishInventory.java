package com.yu.takeout.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Table;
import com.yu.takeout.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 菜品库存表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "菜品库存表")
@Table(value = "dish_inventory", comment = "菜品库存表")
public class DishInventory extends BaseEntity implements Serializable {

    @Column("dish_id")
    @Schema(description = "菜品id")
    private Long dishId;

    @Schema(description = "可用库存")
    private Integer available;

    @Schema(description = "冻结库存")
    private Integer frozen;
}
