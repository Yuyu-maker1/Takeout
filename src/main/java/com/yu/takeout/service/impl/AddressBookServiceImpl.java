package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.AddressBookMapper;
import com.yu.takeout.service.AddressBookService;
import com.yu.takeout.entity.AddressBook;
import com.yu.takeout.dto.AddressBookSaveDTO;
import com.yu.takeout.dto.AddressBookUpdateDTO;
import com.yu.takeout.dto.AddressBookQueryDTO;
import com.yu.takeout.vo.AddressBookVO;
import com.yu.takeout.converter.AddressBookConverter;
import org.springframework.stereotype.Service;

@Service
public class AddressBookServiceImpl extends ServiceImpl<AddressBookMapper, AddressBook>
            implements AddressBookService {

    private final AddressBookConverter converter = AddressBookConverter.INSTANCE;

    @Override
    public Long save(AddressBookSaveDTO dto) {
        AddressBook e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(AddressBookUpdateDTO dto) {
        AddressBook e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public AddressBookVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<AddressBookVO> page(AddressBookQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<AddressBook> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<AddressBook> entPage = page(page, qw);
        Page<AddressBookVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}