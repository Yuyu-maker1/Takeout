package com.yu.takeout.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Table;
import com.yu.takeout.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 角色-权限关联表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "角色权限关联表")
@Table(value = "sys_role_permission", comment = "角色权限关联表")
public class SysRolePermission extends BaseEntity implements Serializable {

    @Column("role_id")
    @Schema(description = "角色id")
    private Long roleId;

    @Column("permission_id")
    @Schema(description = "权限id")
    private Long permissionId;
}
