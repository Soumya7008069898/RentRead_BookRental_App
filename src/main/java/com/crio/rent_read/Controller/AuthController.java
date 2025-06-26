package com.crio.rent_read.Controller;

import jakarta.validation.Valid;
import com.crio.rent_read.DTO.RequestDTO.LoginDto;
import com.crio.rent_read.DTO.RequestDTO.UserRequestDto;
import com.crio.rent_read.DTO.ResponseDTO.UserResponseDto;
import com.crio.rent_read.Entity.User;
import com.crio.rent_read.Mapper.UserMapper;
import com.crio.rent_read.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    //controller method for signup which is public endpoint
    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto> registerUser(@Valid @RequestBody UserRequestDto request){
        User user=authService.registerUser(request);
        UserResponseDto response=UserMapper.convertToDto(user);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    //controller method for login which is public endpoint
    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> loginUser(@Valid @RequestBody LoginDto request){
        User user=authService.loginUser(request);
        UserResponseDto response=UserMapper.convertToDto(user);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
