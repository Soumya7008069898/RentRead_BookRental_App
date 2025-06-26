package com.crio.rent_read.DTO.RequestDTO;

import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
import com.crio.rent_read.Entity.Enum.Genre;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//dto used for updating book (because we have to passID as parameter and also in requestbody as per the requirement)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestWithIdDto {
    
    @NotNull(message="id cannot be blank")
    private Long id;    

    @NotBlank(message="title cannot be blank")
    private String title;

    @NotBlank(message="author name cannot be blank")
    private String author;

    @NotNull(message="genre cannot be blank")
    private Genre genre;

    @NotNull(message= "availibility status cannot be blank")
    private AvailabilityStatus availabilityStatus;

}
