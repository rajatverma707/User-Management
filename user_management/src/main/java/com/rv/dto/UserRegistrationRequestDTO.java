package com.rv.dto;

import lombok.Data;

@Data
public class UserRegistrationRequestDTO {

    private String name;
    private String email;
    private String phone;
    private Integer country_id;
    private Integer state_id;
    private Integer city_id;
    
}
