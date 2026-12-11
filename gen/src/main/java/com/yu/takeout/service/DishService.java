package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Dish;
import com.yu.takeout.dto.DishSaveDTO;
import com.yu.takeout.dto.DishUpdateDTO;
import com.yu.takeout.dto.DishQueryDTO;
import com.yu.takeout.vo.DishVO;

public interface DishService extends IService<Dish> {

    Long save(DishSaveDTO dto);
    Boolean update(DishUpdateDTO dto);
    DishVO detail(Long id);
    Page<DishVO> page(DishQueryDTO qo);
}