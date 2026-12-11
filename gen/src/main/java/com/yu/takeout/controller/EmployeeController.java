package com.yu.takeout.controller;

import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Employee;
import com.yu.takeout.service.EmployeeService;
import com.yu.takeout.dto.EmployeeSaveDTO;
import com.yu.takeout.dto.EmployeeUpdateDTO;
import com.yu.takeout.dto.EmployeeQueryDTO;
import com.yu.takeout.vo.EmployeeVO;
import com.yu.takeout.common.ResultVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
@Tag(name = "员工信息")
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    @Operation(summary = "新增")
    public ResultVo<Long> save(@RequestBody @Valid EmployeeSaveDTO dto) {
        return ResultVo.success(service.save(dto));
    }

    @PutMapping
    @Operation(summary = "修改")
    public ResultVo<Boolean> update(@RequestBody @Valid EmployeeUpdateDTO dto) {
        return ResultVo.success(service.update(dto));
    }

    @GetMapping("/info/{id}")
    @Operation(summary = "详情")
    public ResultVo<EmployeeVO> detail(@PathVariable Long id) {
        return ResultVo.success(service.detail(id));
    }

    @PostMapping("/page")
    @Operation(summary = "分页")
    public ResultVo<Page<EmployeeVO>> page(@RequestBody EmployeeQueryDTO qo) {
        return ResultVo.success(service.page(qo));
    }
        
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public ResultVo<Boolean> delete(@PathVariable Long id) {
        return ResultVo.success(service.removeById(id));
    }

   @DeleteMapping("/batch")
   @Operation(summary = "批量删除")
   public ResultVo<Boolean> deleteBatch(@RequestBody List<Long> ids) {
       return ResultVo.success(service.removeByIds(ids));
   }
}