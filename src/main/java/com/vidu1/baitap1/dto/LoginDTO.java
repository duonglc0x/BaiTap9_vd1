package com.vidu1.baitap1.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(
    @NotBlank(message = "Username hoặc email không được để trống") String login,
    @NotBlank(message = "Mật khẩu không được để trống") String password
) { }
