package com.rv.service;

import com.rv.dto.UserRegistrationRequestDTO;
import com.rv.entity.City;
import com.rv.entity.Country;
import com.rv.entity.State;
import com.rv.entity.User;
import com.rv.repository.CityRepository;
import com.rv.repository.CountryRepository;
import com.rv.repository.StateRepository;
import com.rv.repository.UserRepository;
import com.rv.utility.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserServiceImpl implements  UserService{

    @Autowired
    UserRepository userRepository;

    @Autowired
    CountryRepository countryRepository;

    @Autowired
    StateRepository stateRepository;

    @Autowired
    CityRepository cityRepository;

    @Autowired
    EmailService emailService;

    @Override
    public String registerUser(UserRegistrationRequestDTO request) {
        String statusMsg="";
        if(isEmailAvailable(request.getEmail())){
            Country country =  countryRepository.findById(request.getCountry_id())
                    .orElseThrow(()-> new RuntimeException("Country not found"));

            State state= stateRepository.findById(request.getState_id())
                    .orElseThrow(()-> new RuntimeException("State not found"));

            City city = cityRepository.findById(request.getCity_id())
                    .orElseThrow(()-> new RuntimeException("City not found"));

            User user = new User();
            user.setCountry(country);
            user.setState(state);
            user.setCity(city);
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPhone(request.getPhone());
            user.setPwdUpdated(false);
            user.setFirstLogin(true);
            user.setCreatedDate(LocalDateTime.now());


            // generate password
            String password = generateRandomPassword(10);

            user.setPassword(password);
            User userObj = userRepository.save(user);

            // send password via email
            String body = "Hello " + request.getName() + ",\n\n" +
                    "Your account has been created.\n" +
                    "Your temporary password is: " + password +
                    "\n\nPlease change your password after login.\n";

            emailService.sendEmail(request.getEmail(), "Your Account Password", body);
            if(userObj!= null){
                statusMsg = "Registration successful! A temporary password has been sent to your mail.Please check your inbox to log in";
            }else{
                statusMsg = "Registration failed,please try after sometime";
            }

        }else{
             statusMsg="This email is already registered.Please login instead";
        }

        return statusMsg;
    }

    public String generateRandomPassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789"
                + "!@#$%^&*()_-+=<>?";

        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }

    @Override
    public String resetPassword(String email, String oldPass, String newPass, String confirmPass) {
     String statusMsg ="";
      Optional<User> optionalUser =  userRepository.findByEmail(email);
      if(optionalUser.isPresent() ){
          User user = optionalUser.get();
          if(!user.getPwdUpdated()){
              if(oldPass.equals(user.getPassword())){
                  if(newPass.equals(confirmPass)){
                      user.setPassword(newPass);
                      user.setUpdatedDate(LocalDateTime.now());
                      user.setPwdUpdated(true);
                      User userObj = userRepository.save(user);
                      if(userObj!= null){
                          statusMsg ="Password updated successfully!Please login with your new password";
                      }else{
                          statusMsg ="Failed to reset password,please try after sometime";
                      }
                  }else{
                      statusMsg ="New Password and Confirm Password do not match";
                  }
              }else{
                  statusMsg ="Old Password is incorrect.Please try again.";
              }
          }else{
              statusMsg ="Your password is already set.Redirecting to login page...";
          }
      }


        return statusMsg;
    }

    @Override
    public String login(String email, String password) {
        String statusMsg ="";

        Optional<User> optionalUser =
                userRepository.findByEmailAndPassword(email, password);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
                if(user.getFirstLogin()){
                    user.setFirstLogin(false);
                    userRepository.save(user);
                    statusMsg = "Welcome! Since this is your first login,please reset your password.";
                }else {
                    statusMsg = "Login Successful! Redirecting to Dashboard...";
                }
        } else {
            statusMsg = "Invalid email or password.Please try again.";
        }
        return statusMsg;
    }
 public Boolean isEmailAvailable(String email){
     Optional<User> optionalUser = userRepository.findByEmail(email);
     if(optionalUser.isPresent()){
         return false;
     }else{
          return true;
      }
 }
}
