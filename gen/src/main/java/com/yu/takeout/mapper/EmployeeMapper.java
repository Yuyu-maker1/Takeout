package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

/**
 * 员工信息 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {

}