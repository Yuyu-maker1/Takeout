package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.DishFlavor;
import com.yu.takeout.dto.DishFlavorSaveDTO;
import com.yu.takeout.dto.DishFlavorUpdateDTO;
import com.yu.takeout.dto.DishFlavorQueryDTO;
import com.yu.takeout.vo.DishFlavorVO;

public interface DishFlavorService extends IService<DishFlavor> {

    Long save(DishFlavorSaveDTO dto);
    Boolean update(DishFlavorUpdateDTO dto);
    DishFlavorVO detail(Long id);
    Page<DishFlavorVO> page(DishFlavorQueryDTO qo);
}