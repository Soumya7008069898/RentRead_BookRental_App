package com.crio.rent_read.Mapper;

import com.crio.rent_read.DTO.ResponseDTO.UserResponseDto;
import com.crio.rent_read.Entity.User;

public class UserMapper {
    public static UserResponseDto convertToDto(User user){
        UserResponseDto response=new UserResponseDto();
        response.setEmail(user.getEmail());
        response.setId(user.getId());
        response.setFirstName(user.getFirstname());
        response.setLastName(user.getLastname());
        response.setRole(user.getRole());
        return response;
    }
}
