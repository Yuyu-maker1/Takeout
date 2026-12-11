package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.DishFlavor;
import org.apache.ibatis.annotations.Mapper;

/**
 * 菜品口味关系表 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface DishFlavorMapper extends BaseMapper<DishFlavor> {

}