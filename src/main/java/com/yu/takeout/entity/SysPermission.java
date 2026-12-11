package com.yu.takeout.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Table;
import com.yu.takeout.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 权限表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "权限表")
@Table(value = "sys_permission", comment = "权限表")
public class SysPermission extends BaseEntity implements Serializable {

    @Column("permission_name")
    @Schema(description = "权限名称")
    private String permissionName;

    @Column("permission_code")
    @Schema(description = "权限标识，如 user:add")
    private String permissionCode;

    @Column("resource_type")
    @Schema(description = "资源类型")
    private String resourceType;

    @Schema(description = "菜单路径")
    private String path;

    @Column("parent_id")
    @Schema(description = "父级id")
    private Long parentId;

    @Schema(description = "排序")
    private Integer sort;
}
