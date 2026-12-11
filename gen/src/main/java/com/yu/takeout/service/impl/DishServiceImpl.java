package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.DishMapper;
import com.yu.takeout.service.DishService;
import com.yu.takeout.entity.Dish;
import com.yu.takeout.dto.DishSaveDTO;
import com.yu.takeout.dto.DishUpdateDTO;
import com.yu.takeout.dto.DishQueryDTO;
import com.yu.takeout.vo.DishVO;
import com.yu.takeout.converter.DishConverter;
import org.springframework.stereotype.Service;

@Service
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish>
            implements DishService {

    private final DishConverter converter = DishConverter.INSTANCE;

    @Override
    public Long save(DishSaveDTO dto) {
        Dish e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(DishUpdateDTO dto) {
        Dish e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public DishVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<DishVO> page(DishQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<Dish> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<Dish> entPage = page(page, qw);
        Page<DishVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}