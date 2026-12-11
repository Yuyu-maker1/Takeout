package com.yu.takeout.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Orders;
import com.yu.takeout.service.OrdersService;
import com.yu.takeout.dto.OrdersSaveDTO;
import com.yu.takeout.dto.OrdersUpdateDTO;
import com.yu.takeout.dto.OrdersQueryDTO;
import com.yu.takeout.vo.OrdersVO;
import com.yu.takeout.common.ResultVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Tag(name = "订单表")
public class OrdersController {

    private final OrdersService service;

    @PostMapping
    @Operation(summary = "新增")
    public ResultVo<Long> save(@RequestBody @Valid OrdersSaveDTO dto) {
        return ResultVo.success(service.save(dto));
    }

    @PostMapping("/pay/{id}")
    @Operation(summary = "支付订单并发送 order.paid 事件")
    public ResultVo<Boolean> pay(@PathVariable Long id) {
        return ResultVo.success(service.pay(id));
    }

    @PutMapping
    @Operation(summary = "修改")
    public ResultVo<Boolean> update(@RequestBody @Valid OrdersUpdateDTO dto) {
        return ResultVo.success(service.update(dto));
    }

    @GetMapping("/info/{id}")
    @Operation(summary = "详情")
    public ResultVo<OrdersVO> detail(@PathVariable Long id) {
        return ResultVo.success(service.detail(id));
    }

    @PostMapping("/page")
    @Operation(summary = "分页")
    public ResultVo<Page<OrdersVO>> page(@RequestBody OrdersQueryDTO qo) {
        return ResultVo.success(service.page(qo));
    }
        
    @DeleteMapping("/{id}")
    @SaCheckPermission("order:delete")
    @Operation(summary = "删除")
    public ResultVo<Boolean> delete(@PathVariable Long id) {
        return ResultVo.success(service.removeById(id));
    }

   @DeleteMapping("/batch")
   @SaCheckPermission("order:delete")
   @Operation(summary = "批量删除")
   public ResultVo<Boolean> deleteBatch(@RequestBody List<Long> ids) {
       return ResultVo.success(service.removeByIds(ids));
   }
}