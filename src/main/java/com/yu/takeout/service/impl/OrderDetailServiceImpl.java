package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.OrderDetailMapper;
import com.yu.takeout.service.OrderDetailService;
import com.yu.takeout.entity.OrderDetail;
import com.yu.takeout.dto.OrderDetailSaveDTO;
import com.yu.takeout.dto.OrderDetailUpdateDTO;
import com.yu.takeout.dto.OrderDetailQueryDTO;
import com.yu.takeout.vo.OrderDetailVO;
import com.yu.takeout.converter.OrderDetailConverter;
import org.springframework.stereotype.Service;

@Service
public class OrderDetailServiceImpl extends ServiceImpl<OrderDetailMapper, OrderDetail>
            implements OrderDetailService {

    private final OrderDetailConverter converter = OrderDetailConverter.INSTANCE;

    @Override
    public Long save(OrderDetailSaveDTO dto) {
        OrderDetail e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(OrderDetailUpdateDTO dto) {
        OrderDetail e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public OrderDetailVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<OrderDetailVO> page(OrderDetailQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<OrderDetail> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<OrderDetail> entPage = page(page, qw);
        Page<OrderDetailVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}