package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.ShoppingCartMapper;
import com.yu.takeout.service.ShoppingCartService;
import com.yu.takeout.entity.ShoppingCart;
import com.yu.takeout.dto.ShoppingCartSaveDTO;
import com.yu.takeout.dto.ShoppingCartUpdateDTO;
import com.yu.takeout.dto.ShoppingCartQueryDTO;
import com.yu.takeout.vo.ShoppingCartVO;
import com.yu.takeout.converter.ShoppingCartConverter;
import org.springframework.stereotype.Service;

@Service
public class ShoppingCartServiceImpl extends ServiceImpl<ShoppingCartMapper, ShoppingCart>
            implements ShoppingCartService {

    private final ShoppingCartConverter converter = ShoppingCartConverter.INSTANCE;

    @Override
    public Long save(ShoppingCartSaveDTO dto) {
        ShoppingCart e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(ShoppingCartUpdateDTO dto) {
        ShoppingCart e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public ShoppingCartVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<ShoppingCartVO> page(ShoppingCartQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<ShoppingCart> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<ShoppingCart> entPage = page(page, qw);
        Page<ShoppingCartVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}