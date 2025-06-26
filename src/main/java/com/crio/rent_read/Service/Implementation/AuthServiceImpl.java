package com.crio.rent_read.Service.Implementation;

import com.crio.rent_read.DTO.RequestDTO.LoginDto;
import com.crio.rent_read.DTO.RequestDTO.UserRequestDto;
import com.crio.rent_read.Entity.User;
import com.crio.rent_read.Entity.Enum.Role;
import com.crio.rent_read.Repository.UserRepository;
import com.crio.rent_read.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;
    //service method to register user.
    @Override
    public User registerUser(UserRequestDto request) {
        // TODO Auto-generated method stub
        //setting the role if not present
        if(request.getRole()==null){
            request.setRole(Role.USER);
        }
        //creating user
        User user=User.builder()
                  .firstname(request.getFirstName())
                  .lastname(request.getLastName())
                  .email(request.getEmail())
                  .password(passwordEncoder.encode(request.getPassword()))
                  .role(request.getRole())
                  .build();
       
        return  userRepository.save(user);
    }
    //service method to authenticate the user login and return the data(as per the requirement)
    @Override
    public User loginUser(LoginDto request) {
        // TODO Auto-generated method stub
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()));
        return userRepository.findByEmail(request.getEmail())
                             .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
    
}
