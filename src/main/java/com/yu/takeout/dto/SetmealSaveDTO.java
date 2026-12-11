package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "Setmeal 新增请求")
public class SetmealSaveDTO implements Serializable {

    @Schema(description = "菜品分类id")
    private Long categoryId;
    @Schema(description = "套餐名称")
    private String name;
    @Schema(description = "套餐价格")
    private java.math.BigDecimal price;
    @Schema(description = "状态 0:停用 1:启用")
    private Integer status;
    @Schema(description = "编码")
    private String code;
    @Schema(description = "描述信息")
    private String description;
    @Schema(description = "图片")
    private String image;
}