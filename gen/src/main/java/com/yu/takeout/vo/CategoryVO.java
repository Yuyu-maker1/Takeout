package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "Category 视图对象")
public class CategoryVO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "类型   1 菜品分类 2 套餐分类")
    private Integer type;
    @Schema(description = "分类名称")
    private String name;
    @Schema(description = "顺序")
    private Integer sort;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}