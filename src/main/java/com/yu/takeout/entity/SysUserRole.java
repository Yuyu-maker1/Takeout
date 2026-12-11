package com.yu.takeout.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Table;
import com.yu.takeout.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 用户-角色关联表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "用户角色关联表")
@Table(value = "sys_user_role", comment = "用户角色关联表")
public class SysUserRole extends BaseEntity implements Serializable {

    @Column("user_id")
    @Schema(description = "用户id")
    private Long userId;

    @Column("role_id")
    @Schema(description = "角色id")
    private Long roleId;
}
