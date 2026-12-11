package #(packageConfig.controllerPackage);

import com.mybatisflex.core.paginate.Page;
import #(packageConfig.entityPackage).#(table.buildEntityClassName());
import #(packageConfig.servicePackage).#(table.buildServiceClassName());
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())SaveDTO;
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())UpdateDTO;
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())QueryDTO;
import #(packageConfig.basePackage).vo.#(table.buildEntityClassName())VO;
import #(packageConfig.basePackage).common.ResultVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/#(table.name)")
@RequiredArgsConstructor
@Tag(name = "#(table.comment ?? table.name)")
public class #(table.buildControllerClassName()) {

    private final #(table.buildServiceClassName()) service;

    @PostMapping
    @Operation(summary = "新增")
    public ResultVo<Long> save(@RequestBody @Valid #(table.buildEntityClassName())SaveDTO dto) {
        return ResultVo.success(service.save(dto));
    }

    @PutMapping
    @Operation(summary = "修改")
    public ResultVo<Boolean> update(@RequestBody @Valid #(table.buildEntityClassName())UpdateDTO dto) {
        return ResultVo.success(service.update(dto));
    }

    @GetMapping("/info/{id}")
    @Operation(summary = "详情")
    public ResultVo<#(table.buildEntityClassName())VO> detail(@PathVariable Long id) {
        return ResultVo.success(service.detail(id));
    }

    @PostMapping("/page")
    @Operation(summary = "分页")
    public ResultVo<Page<#(table.buildEntityClassName())VO>> page(@RequestBody #(table.buildEntityClassName())QueryDTO qo) {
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