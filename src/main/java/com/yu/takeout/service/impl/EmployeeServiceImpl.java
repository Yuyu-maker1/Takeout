package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.EmployeeMapper;
import com.yu.takeout.service.EmployeeService;
import com.yu.takeout.entity.Employee;
import com.yu.takeout.dto.EmployeeSaveDTO;
import com.yu.takeout.dto.EmployeeUpdateDTO;
import com.yu.takeout.dto.EmployeeQueryDTO;
import com.yu.takeout.vo.EmployeeVO;
import com.yu.takeout.converter.EmployeeConverter;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee>
            implements EmployeeService {

    private final EmployeeConverter converter = EmployeeConverter.INSTANCE;

    @Override
    public Long save(EmployeeSaveDTO dto) {
        Employee e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(EmployeeUpdateDTO dto) {
        Employee e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public EmployeeVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<EmployeeVO> page(EmployeeQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<Employee> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<Employee> entPage = page(page, qw);
        Page<EmployeeVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}