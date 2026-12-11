package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单表 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {

}