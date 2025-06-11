package com.crio.rent_read.Service;

import com.crio.rent_read.DTO.RequestDTO.LoginDto;
import com.crio.rent_read.DTO.RequestDTO.UserRequestDto;
import com.crio.rent_read.Entity.User;

public interface AuthService {
    User registerUser(UserRequestDto request);
    User loginUser(LoginDto request);
}
