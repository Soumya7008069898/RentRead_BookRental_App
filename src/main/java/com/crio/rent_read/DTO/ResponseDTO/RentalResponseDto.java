package com.crio.rent_read.DTO.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentalResponseDto {
    private Long id;
    private BookResponseDto book;
    private LocalDate rentedAt;
    private LocalDate returnDate;
}
