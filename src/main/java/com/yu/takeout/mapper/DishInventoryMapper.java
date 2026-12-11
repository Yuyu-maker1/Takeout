package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.DishInventory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 菜品库存 Mapper
 */
@Mapper
public interface DishInventoryMapper extends BaseMapper<DishInventory> {

    @Update("""
            UPDATE dish_inventory
            SET available = available - #{number},
                frozen = frozen + #{number},
                update_time = NOW()
            WHERE dish_id = #{dishId}
              AND is_deleted = 0
              AND available >= #{number}
            """)
    int deduct(@Param("dishId") Long dishId, @Param("number") Integer number);

    @Update("""
            UPDATE dish_inventory
            SET available = available + #{number},
                frozen = GREATEST(frozen - #{number}, 0),
                update_time = NOW()
            WHERE dish_id = #{dishId}
              AND is_deleted = 0
            """)
    int restore(@Param("dishId") Long dishId, @Param("number") Integer number);

    @Select("""
            SELECT available
            FROM dish_inventory
            WHERE dish_id = #{dishId}
              AND is_deleted = 0
            """)
    Integer selectAvailableByDishId(@Param("dishId") Long dishId);
}
