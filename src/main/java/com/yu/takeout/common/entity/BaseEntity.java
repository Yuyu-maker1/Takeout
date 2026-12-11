package com.yu.takeout.common.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
//import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class BaseEntity implements Serializable {

    @Id(keyType = KeyType.Generator, value = "snowFlakeId") // 使用雪花算法生成器
//    @Schema(description = "主键id")
    private Long id;

//    @Schema(description = "创建时间")
//    @Column(onInsertValue = "now()")
    private LocalDateTime createTime;

//    @Schema(description = "更新时间")
//    @Column(onInsertValue = "now()", onUpdateValue = "now()")
    private LocalDateTime updateTime;

//    @Schema(description = "创建人")
    private Long createUser;

//    @Schema(description = "修改人")
    private Long updateUser;

//    @Schema(description = "是否删除：0未删 1已删")
    @Column(isLogicDelete = true)
    private Integer isDeleted;

//    @Schema(description = "乐观锁版本")
    @Column(version = true)
    private Integer version;
}
