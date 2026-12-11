package com.yu.takeout.controller;

import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Dish;
import com.yu.takeout.service.DishService;
import com.yu.takeout.dto.DishSaveDTO;
import com.yu.takeout.dto.DishUpdateDTO;
import com.yu.takeout.dto.DishQueryDTO;
import com.yu.takeout.vo.DishVO;
import com.yu.takeout.common.ResultVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dish")
@RequiredArgsConstructor
@Tag(name = "菜品管理")
public class DishController {

    private final DishService service;

    @PostMapping
    @Operation(summary = "新增")
    public ResultVo<Long> save(@RequestBody @Valid DishSaveDTO dto) {
        return ResultVo.success(service.save(dto));
    }

    @PutMapping
    @Operation(summary = "修改")
    public ResultVo<Boolean> update(@RequestBody @Valid DishUpdateDTO dto) {
        return ResultVo.success(service.update(dto));
    }

    @GetMapping("/info/{id}")
    @Operation(summary = "详情")
    public ResultVo<DishVO> detail(@PathVariable Long id) {
        return ResultVo.success(service.detail(id));
    }

    @PostMapping("/page")
    @Operation(summary = "分页")
    public ResultVo<Page<DishVO>> page(@RequestBody DishQueryDTO qo) {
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