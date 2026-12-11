package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "Agents 修改请求")
public class AgentsUpdateDTO implements Serializable {

    @Schema(description = "主键ID", required = true)
    private Long id;

    @Schema(description = "")
    private String name;
    @Schema(description = "")
    private String code;
    @Schema(description = "")
    private String status;
}