package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "Setmeal 查询条件")
public class SetmealQueryDTO implements Serializable {

    @Schema(description = "页码", example = "1")
    private Integer pageNumber = 1;

    @Schema(description = "每页条数", example = "10")
    private Integer pageSize = 10;

    @Schema(description = "排序字段，如 create_time desc")
    private String orderBy;

    @Schema(description = "关键字模糊查询")
    private String keyword;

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