package com.yu.takeout.controller;

import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Setmeal;
import com.yu.takeout.service.SetmealService;
import com.yu.takeout.dto.SetmealSaveDTO;
import com.yu.takeout.dto.SetmealUpdateDTO;
import com.yu.takeout.dto.SetmealQueryDTO;
import com.yu.takeout.vo.SetmealVO;
import com.yu.takeout.common.ResultVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/setmeal")
@RequiredArgsConstructor
@Tag(name = "套餐")
public class SetmealController {

    private final SetmealService service;

    @PostMapping
    @Operation(summary = "新增")
    public ResultVo<Long> save(@RequestBody @Valid SetmealSaveDTO dto) {
        return ResultVo.success(service.save(dto));
    }

    @PutMapping
    @Operation(summary = "修改")
    public ResultVo<Boolean> update(@RequestBody @Valid SetmealUpdateDTO dto) {
        return ResultVo.success(service.update(dto));
    }

    @GetMapping("/info/{id}")
    @Operation(summary = "详情")
    public ResultVo<SetmealVO> detail(@PathVariable Long id) {
        return ResultVo.success(service.detail(id));
    }

    @PostMapping("/page")
    @Operation(summary = "分页")
    public ResultVo<Page<SetmealVO>> page(@RequestBody SetmealQueryDTO qo) {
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