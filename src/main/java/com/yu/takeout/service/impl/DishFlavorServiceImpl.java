package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.DishFlavorMapper;
import com.yu.takeout.service.DishFlavorService;
import com.yu.takeout.entity.DishFlavor;
import com.yu.takeout.dto.DishFlavorSaveDTO;
import com.yu.takeout.dto.DishFlavorUpdateDTO;
import com.yu.takeout.dto.DishFlavorQueryDTO;
import com.yu.takeout.vo.DishFlavorVO;
import com.yu.takeout.converter.DishFlavorConverter;
import org.springframework.stereotype.Service;

@Service
public class DishFlavorServiceImpl extends ServiceImpl<DishFlavorMapper, DishFlavor>
            implements DishFlavorService {

    private final DishFlavorConverter converter = DishFlavorConverter.INSTANCE;

    @Override
    public Long save(DishFlavorSaveDTO dto) {
        DishFlavor e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(DishFlavorUpdateDTO dto) {
        DishFlavor e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public DishFlavorVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<DishFlavorVO> page(DishFlavorQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<DishFlavor> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<DishFlavor> entPage = page(page, qw);
        Page<DishFlavorVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}