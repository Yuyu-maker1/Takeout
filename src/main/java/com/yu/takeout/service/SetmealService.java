package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Setmeal;
import com.yu.takeout.dto.SetmealSaveDTO;
import com.yu.takeout.dto.SetmealUpdateDTO;
import com.yu.takeout.dto.SetmealQueryDTO;
import com.yu.takeout.vo.SetmealVO;

public interface SetmealService extends IService<Setmeal> {

    Long save(SetmealSaveDTO dto);
    Boolean update(SetmealUpdateDTO dto);
    SetmealVO detail(Long id);
    Page<SetmealVO> page(SetmealQueryDTO qo);
}