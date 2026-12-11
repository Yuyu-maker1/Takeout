package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.SetmealDish;
import com.yu.takeout.dto.SetmealDishSaveDTO;
import com.yu.takeout.dto.SetmealDishUpdateDTO;
import com.yu.takeout.dto.SetmealDishQueryDTO;
import com.yu.takeout.vo.SetmealDishVO;

public interface SetmealDishService extends IService<SetmealDish> {

    Long save(SetmealDishSaveDTO dto);
    Boolean update(SetmealDishUpdateDTO dto);
    SetmealDishVO detail(Long id);
    Page<SetmealDishVO> page(SetmealDishQueryDTO qo);
}