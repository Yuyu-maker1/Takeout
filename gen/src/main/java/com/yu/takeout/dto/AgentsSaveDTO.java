package com.yu.takeout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "Agents 新增请求")
public class AgentsSaveDTO implements Serializable {

    @Schema(description = "")
    private String name;
    @Schema(description = "")
    private String code;
    @Schema(description = "")
    private String status;
}