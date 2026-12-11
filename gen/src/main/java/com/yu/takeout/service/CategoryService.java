package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Category;
import com.yu.takeout.dto.CategorySaveDTO;
import com.yu.takeout.dto.CategoryUpdateDTO;
import com.yu.takeout.dto.CategoryQueryDTO;
import com.yu.takeout.vo.CategoryVO;

public interface CategoryService extends IService<Category> {

    Long save(CategorySaveDTO dto);
    Boolean update(CategoryUpdateDTO dto);
    CategoryVO detail(Long id);
    Page<CategoryVO> page(CategoryQueryDTO qo);
}