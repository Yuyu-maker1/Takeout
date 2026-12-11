package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.SysUserMapper;
import com.yu.takeout.service.SysUserService;
import com.yu.takeout.entity.SysUser;
import com.yu.takeout.dto.SysUserSaveDTO;
import com.yu.takeout.dto.SysUserUpdateDTO;
import com.yu.takeout.dto.SysUserQueryDTO;
import com.yu.takeout.vo.SysUserVO;
import com.yu.takeout.converter.SysUserConverter;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
            implements SysUserService {

    private final SysUserConverter converter = SysUserConverter.INSTANCE;

    @Override
    public Long save(SysUserSaveDTO dto) {
        SysUser e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(SysUserUpdateDTO dto) {
        SysUser e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public SysUserVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<SysUserVO> page(SysUserQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<SysUser> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<SysUser> entPage = page(page, qw);
        Page<SysUserVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}