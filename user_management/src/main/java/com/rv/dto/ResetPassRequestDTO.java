package com.rv.dto;

import lombok.Data;

@Data
public class ResetPassRequestDTO {

    private String email;
    private String oldPass;
    private String newPass;
    private String confirmPass;
}
