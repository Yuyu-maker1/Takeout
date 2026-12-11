package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.OrderDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 订单明细表 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface OrderDetailMapper extends BaseMapper<OrderDetail> {

    @Select("""
            SELECT * FROM order_detail
            WHERE order_id = #{orderId}
              AND is_deleted = 0
            """)
    List<OrderDetail> selectByOrderId(@Param("orderId") Long orderId);
}