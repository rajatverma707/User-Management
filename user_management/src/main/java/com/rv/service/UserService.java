package com.rv.service;

import com.rv.dto.UserRegistrationRequestDTO;

public interface UserService {

    public String registerUser(UserRegistrationRequestDTO registrationRequest);

    public  String resetPassword(String email, String oldPass, String newPass, String confirmPass);

    public String login(String email,String password);

}
