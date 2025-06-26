package com.crio.rent_read.DTO.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
import com.crio.rent_read.Entity.Enum.Genre;
//returns the response for book data
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResponseDto {
    private Long id;
    private String title;
    private String author;
    private Genre genre;
    private AvailabilityStatus availabilityStatus;
}
