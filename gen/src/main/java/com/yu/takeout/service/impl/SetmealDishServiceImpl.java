package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.SetmealDishMapper;
import com.yu.takeout.service.SetmealDishService;
import com.yu.takeout.entity.SetmealDish;
import com.yu.takeout.dto.SetmealDishSaveDTO;
import com.yu.takeout.dto.SetmealDishUpdateDTO;
import com.yu.takeout.dto.SetmealDishQueryDTO;
import com.yu.takeout.vo.SetmealDishVO;
import com.yu.takeout.converter.SetmealDishConverter;
import org.springframework.stereotype.Service;

@Service
public class SetmealDishServiceImpl extends ServiceImpl<SetmealDishMapper, SetmealDish>
            implements SetmealDishService {

    private final SetmealDishConverter converter = SetmealDishConverter.INSTANCE;

    @Override
    public Long save(SetmealDishSaveDTO dto) {
        SetmealDish e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(SetmealDishUpdateDTO dto) {
        SetmealDish e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public SetmealDishVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<SetmealDishVO> page(SetmealDishQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<SetmealDish> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<SetmealDish> entPage = page(page, qw);
        Page<SetmealDishVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}