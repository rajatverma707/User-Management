package com.rv.controller;

import com.rv.dto.ResetPassRequestDTO;
import com.rv.dto.UserRegistrationRequestDTO;
import com.rv.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {


    @Autowired
    UserService userService;

    @PostMapping("/register")
    private String registerUser(@RequestBody UserRegistrationRequestDTO registrationRequest){
        String responseMsg="";
        if(registrationRequest!= null){
            responseMsg =    userService.registerUser(registrationRequest);
        }else{
            responseMsg = "Please fill all required fields to complete registration.";
        }
        return responseMsg;
    }

      @PostMapping("/reset-pass")
      private  String resetPassword(@RequestBody ResetPassRequestDTO resetPassRequestDTO){
            String responseMsg="";
            if(resetPassRequestDTO.getEmail()!= null && resetPassRequestDTO.getOldPass()!= null && resetPassRequestDTO.getNewPass() != null && resetPassRequestDTO.getConfirmPass()!= null){
                responseMsg =  userService.resetPassword(resetPassRequestDTO.getEmail(), resetPassRequestDTO.getOldPass(), resetPassRequestDTO.getNewPass(), resetPassRequestDTO.getConfirmPass());
            }else{
                responseMsg = "Please fill all required fields to reset password.";
            }

            return responseMsg;
        }

    @PostMapping("/login")
    private  String loginUser(@RequestParam String email,@RequestParam String password){
        String responseMsg="";
        if(email!= null && password!= null){
            responseMsg =  userService.login(email,password);
        }else{
            responseMsg = "Please fill all required fields to login.";
        }

        return responseMsg;
    }
}