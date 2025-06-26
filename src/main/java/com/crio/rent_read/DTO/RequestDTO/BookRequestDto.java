package com.crio.rent_read.DTO.RequestDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
import com.crio.rent_read.Entity.Enum.Genre;
//Dto used for creating book
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDto {

    @NotBlank(message="title cannot be blank")
    private String title;

    @NotBlank(message="author name cannot be blank")
    private String author;

    @NotNull(message="genre cannot be blank")
    private Genre genre;

    @NotNull(message= "availibility status cannot be blank")
    private AvailabilityStatus availabilityStatus;
     
}
