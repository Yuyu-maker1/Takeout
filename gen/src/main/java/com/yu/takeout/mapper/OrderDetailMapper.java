package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.OrderDetail;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单明细表 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface OrderDetailMapper extends BaseMapper<OrderDetail> {

}