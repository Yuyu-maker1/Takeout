package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.CategoryMapper;
import com.yu.takeout.service.CategoryService;
import com.yu.takeout.entity.Category;
import com.yu.takeout.dto.CategorySaveDTO;
import com.yu.takeout.dto.CategoryUpdateDTO;
import com.yu.takeout.dto.CategoryQueryDTO;
import com.yu.takeout.vo.CategoryVO;
import com.yu.takeout.converter.CategoryConverter;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
            implements CategoryService {

    private final CategoryConverter converter = CategoryConverter.INSTANCE;

    @Override
    public Long save(CategorySaveDTO dto) {
        Category e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(CategoryUpdateDTO dto) {
        Category e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public CategoryVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<CategoryVO> page(CategoryQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<Category> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<Category> entPage = page(page, qw);
        Page<CategoryVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}