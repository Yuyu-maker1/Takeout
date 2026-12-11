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
  * 用户信息
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "用户信息")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "sys_user", comment = "用户信息", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class SysUser extends BaseEntity implements Serializable {

@Column("user_name")
@Schema(description = "用户名")
private String userName;

@Column("password")
@Schema(description = "密码")
private String password;

@Column("name")
@Schema(description = "姓名")
private String name;

@Column("phone")
@Schema(description = "手机号")
private String phone;

@Column("sex")
@Schema(description = "性别")
private String sex;

@Column("id_number")
@Schema(description = "身份证号")
private String idNumber;

@Column("avatar")
@Schema(description = "头像")
private String avatar;

@Column("status")
@Schema(description = "状态 0:禁用，1:正常")
private Integer status;

}