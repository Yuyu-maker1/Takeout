package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "AddressBook 查询条件")
public class AddressBookQueryDTO implements Serializable {

    @Schema(description = "页码", example = "1")
    private Integer pageNumber = 1;

    @Schema(description = "每页条数", example = "10")
    private Integer pageSize = 10;

    @Schema(description = "排序字段，如 create_time desc")
    private String orderBy;

    @Schema(description = "关键字模糊查询")
    private String keyword;

    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "收货人")
    private String consignee;
    @Schema(description = "性别 0 女 1 男")
    private Integer sex;
    @Schema(description = "手机号")
    private String phone;
    @Schema(description = "省级区划编号")
    private String provinceCode;
    @Schema(description = "省级名称")
    private String provinceName;
    @Schema(description = "市级区划编号")
    private String cityCode;
    @Schema(description = "市级名称")
    private String cityName;
    @Schema(description = "区级区划编号")
    private String districtCode;
    @Schema(description = "区级名称")
    private String districtName;
    @Schema(description = "详细地址")
    private String detail;
    @Schema(description = "标签")
    private String label;
    @Schema(description = "默认 0 否 1是")
    private Boolean isDefault;
}