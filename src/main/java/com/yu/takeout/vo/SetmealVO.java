package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "Setmeal 视图对象")
public class SetmealVO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}