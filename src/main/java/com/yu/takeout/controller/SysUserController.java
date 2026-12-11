package com.yu.takeout.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.SysUser;
import com.yu.takeout.service.SysUserService;
import com.yu.takeout.dto.SysUserSaveDTO;
import com.yu.takeout.dto.SysUserUpdateDTO;
import com.yu.takeout.dto.SysUserQueryDTO;
import com.yu.takeout.vo.SysUserVO;
import com.yu.takeout.common.ResultVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sys_user")
@RequiredArgsConstructor
@Tag(name = "用户信息")
public class SysUserController {

    private final SysUserService service;

    @PostMapping
    @SaCheckPermission("user:add")
    @Operation(summary = "新增")
    public ResultVo<Long> save(@RequestBody @Valid SysUserSaveDTO dto) {
        return ResultVo.success(service.save(dto));
    }

    @PutMapping
    @SaCheckPermission("user:update")
    @Operation(summary = "修改")
    public ResultVo<Boolean> update(@RequestBody @Valid SysUserUpdateDTO dto) {
        return ResultVo.success(service.update(dto));
    }

    @GetMapping("/info/{id}")
    @Operation(summary = "详情")
    public ResultVo<SysUserVO> detail(@PathVariable Long id) {
        return ResultVo.success(service.detail(id));
    }

    @PostMapping("/page")
    @SaCheckPermission("user:list")
    @Operation(summary = "分页")
    public ResultVo<Page<SysUserVO>> page(@RequestBody SysUserQueryDTO qo) {
        return ResultVo.success(service.page(qo));
    }
        
    @DeleteMapping("/{id}")
    @SaCheckPermission("user:delete")
    @Operation(summary = "删除")
    public ResultVo<Boolean> delete(@PathVariable Long id) {
        return ResultVo.success(service.removeById(id));
    }

   @DeleteMapping("/batch")
   @SaCheckPermission("user:delete")
   @Operation(summary = "批量删除")
   public ResultVo<Boolean> deleteBatch(@RequestBody List<Long> ids) {
       return ResultVo.success(service.removeByIds(ids));
   }
}