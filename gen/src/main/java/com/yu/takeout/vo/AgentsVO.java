package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(description = "Agents 视图对象")
public class AgentsVO implements Serializable {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "")
    private String name;
    @Schema(description = "")
    private String code;
    @Schema(description = "")
    private String status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}