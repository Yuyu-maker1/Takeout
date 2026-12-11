package com.yu.takeout.entity;


import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.annotation.Column;
import com.yu.takeout.common.listener.CreateOrUpdateListener;
import com.yu.takeout.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.io.Serializable;

/**
  * 地址管理
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "地址管理")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "address_book", comment = "地址管理", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class AddressBook extends BaseEntity implements Serializable {

@Column("user_id")
@Schema(description = "用户id")
private Long userId;

@Column("consignee")
@Schema(description = "收货人")
private String consignee;

@Column("sex")
@Schema(description = "性别 0 女 1 男")
private Integer sex;

@Column("phone")
@Schema(description = "手机号")
private String phone;

@Column("province_code")
@Schema(description = "省级区划编号")
private String provinceCode;

@Column("province_name")
@Schema(description = "省级名称")
private String provinceName;

@Column("city_code")
@Schema(description = "市级区划编号")
private String cityCode;

@Column("city_name")
@Schema(description = "市级名称")
private String cityName;

@Column("district_code")
@Schema(description = "区级区划编号")
private String districtCode;

@Column("district_name")
@Schema(description = "区级名称")
private String districtName;

@Column("detail")
@Schema(description = "详细地址")
private String detail;

@Column("label")
@Schema(description = "标签")
private String label;

@Column("is_default")
@Schema(description = "默认 0 否 1是")
private Boolean isDefault;

}