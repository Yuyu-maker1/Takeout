package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.SetmealMapper;
import com.yu.takeout.service.SetmealService;
import com.yu.takeout.entity.Setmeal;
import com.yu.takeout.dto.SetmealSaveDTO;
import com.yu.takeout.dto.SetmealUpdateDTO;
import com.yu.takeout.dto.SetmealQueryDTO;
import com.yu.takeout.vo.SetmealVO;
import com.yu.takeout.converter.SetmealConverter;
import org.springframework.stereotype.Service;

@Service
public class SetmealServiceImpl extends ServiceImpl<SetmealMapper, Setmeal>
            implements SetmealService {

    private final SetmealConverter converter = SetmealConverter.INSTANCE;

    @Override
    public Long save(SetmealSaveDTO dto) {
        Setmeal e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(SetmealUpdateDTO dto) {
        Setmeal e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public SetmealVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<SetmealVO> page(SetmealQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<Setmeal> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<Setmeal> entPage = page(page, qw);
        Page<SetmealVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}