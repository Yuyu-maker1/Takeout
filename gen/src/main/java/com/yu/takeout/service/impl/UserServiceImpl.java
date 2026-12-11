package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.UserMapper;
import com.yu.takeout.service.UserService;
import com.yu.takeout.entity.User;
import com.yu.takeout.dto.UserSaveDTO;
import com.yu.takeout.dto.UserUpdateDTO;
import com.yu.takeout.dto.UserQueryDTO;
import com.yu.takeout.vo.UserVO;
import com.yu.takeout.converter.UserConverter;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
            implements UserService {

    private final UserConverter converter = UserConverter.INSTANCE;

    @Override
    public Long save(UserSaveDTO dto) {
        User e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(UserUpdateDTO dto) {
        User e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public UserVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<UserVO> page(UserQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<User> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<User> entPage = page(page, qw);
        Page<UserVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}