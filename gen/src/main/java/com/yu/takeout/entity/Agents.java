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
  * agents
  * @author Yu
  * @since 1.0.0
  */
@Schema(description = "agents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "agents", comment = "agents", onInsert = CreateOrUpdateListener.class, onUpdate = CreateOrUpdateListener.class)
public class Agents extends BaseEntity implements Serializable {

@Column("name")
@Schema(description = "")
private String name;

@Column("code")
@Schema(description = "")
private String code;

@Column("status")
@Schema(description = "")
private String status;

}