package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.ShoppingCart;
import com.yu.takeout.dto.ShoppingCartSaveDTO;
import com.yu.takeout.dto.ShoppingCartUpdateDTO;
import com.yu.takeout.dto.ShoppingCartQueryDTO;
import com.yu.takeout.vo.ShoppingCartVO;

public interface ShoppingCartService extends IService<ShoppingCart> {

    Long save(ShoppingCartSaveDTO dto);
    Boolean update(ShoppingCartUpdateDTO dto);
    ShoppingCartVO detail(Long id);
    Page<ShoppingCartVO> page(ShoppingCartQueryDTO qo);
}