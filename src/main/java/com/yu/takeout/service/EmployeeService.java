package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Employee;
import com.yu.takeout.dto.EmployeeSaveDTO;
import com.yu.takeout.dto.EmployeeUpdateDTO;
import com.yu.takeout.dto.EmployeeQueryDTO;
import com.yu.takeout.vo.EmployeeVO;

public interface EmployeeService extends IService<Employee> {

    Long save(EmployeeSaveDTO dto);
    Boolean update(EmployeeUpdateDTO dto);
    EmployeeVO detail(Long id);
    Page<EmployeeVO> page(EmployeeQueryDTO qo);
}