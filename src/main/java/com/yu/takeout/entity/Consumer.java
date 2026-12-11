package com.yu.takeout.entity;
import jakarta.validation.constraints.Email;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@ConfigurationProperties(prefix = "consumer")
@Component
@Data
@Validated
public class Consumer {
    private String username;
    private Integer age;
    private List<String> hobby;
    @Email
    private String email;
    }

