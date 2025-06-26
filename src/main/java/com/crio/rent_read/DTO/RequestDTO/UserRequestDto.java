package com.crio.rent_read.DTO.RequestDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.crio.rent_read.Entity.Enum.Role;
//Dto for registering/creating user
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {

    @Email(message="Invalid email format")
    @NotBlank(message="email cannot be blank")
    private String email;

    @NotBlank(message="password cannot be empty")
    private String password;

    @NotBlank(message="firstname cannot be blank")
    private String firstName;

    @NotBlank(message="lastname cannot be blank")
    private String lastName;

    Role role;
}
