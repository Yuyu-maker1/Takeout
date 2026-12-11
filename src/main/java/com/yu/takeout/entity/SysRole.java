package com.yu.takeout.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Table;
import com.yu.takeout.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 角色表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "角色表")
@Table(value = "sys_role", comment = "角色表")
public class SysRole extends BaseEntity implements Serializable {

    @Column("role_name")
    @Schema(description = "角色名称")
    private String roleName;

    @Column("role_code")
    @Schema(description = "角色编码")
    private String roleCode;

    @Schema(description = "角色描述")
    private String description;

    @Schema(description = "排序")
    private Integer sort;
}
