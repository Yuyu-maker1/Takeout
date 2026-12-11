package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "Category 新增请求")
public class CategorySaveDTO implements Serializable {

    @Schema(description = "类型   1 菜品分类 2 套餐分类")
    private Integer type;
    @Schema(description = "分类名称")
    private String name;
    @Schema(description = "顺序")
    private Integer sort;
}