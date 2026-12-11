package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.Category;
import org.apache.ibatis.annotations.Mapper;

/**
 * 菜品及套餐分类 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

}