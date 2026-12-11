package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.Employee;
import com.yu.takeout.dto.EmployeeSaveDTO;
import com.yu.takeout.dto.EmployeeUpdateDTO;
import com.yu.takeout.vo.EmployeeVO;

@Mapper(componentModel = "spring")
public interface EmployeeConverter {

    EmployeeConverter INSTANCE = Mappers.getMapper(EmployeeConverter.class);

    Employee toEntity(EmployeeSaveDTO dto);

    void updateEntity(EmployeeUpdateDTO dto, @MappingTarget Employee entity);

    EmployeeVO toVo(Employee entity);

    List<EmployeeVO> toVoList(List<Employee> list);
}