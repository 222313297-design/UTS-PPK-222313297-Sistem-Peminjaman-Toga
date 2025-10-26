package com.stis.togarental.dto;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class LoginRequest {
    private String username;
    private String password;
}