package com.Siddharth.SpringRevision_Demo8.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupRequest {
    @NotBlank
    @Size(min = 3, max = 10)
    public String username;

    @NotBlank
    @Email
    public String email;

    @NotBlank
    @Size(min = 8, max = 15)
    public String password;
}
