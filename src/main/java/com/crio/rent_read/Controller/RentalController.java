package com.crio.rent_read.Controller;

import java.util.List;
import com.crio.rent_read.DTO.ResponseDTO.RentalResponseDto;
import com.crio.rent_read.Entity.Rental;
import com.crio.rent_read.Mapper.RentalMapper;
import com.crio.rent_read.Service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rentals")
public class RentalController {
    
    @Autowired
    private RentalService rentalService;
    //controller method which allows both roles to rent book(rental creation)
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping("/users/{userId}/books/{bookId}")
    public ResponseEntity<RentalResponseDto> createRental(@PathVariable("userId") Long userId, @PathVariable("bookId") Long bookId){
        Rental rental=rentalService.rentBook(userId, bookId);
        RentalResponseDto response=RentalMapper.converToDto(rental);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    //controller method which allows both roles to return the book, updating the availavility status of book
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PutMapping("/{rentalId}")
    public ResponseEntity<Void> returnBook(@PathVariable("rentalId") Long rentalId) {
        rentalService.returnBook(rentalId);
        return ResponseEntity.noContent().build();
    }
    //controller method which allows both roles to fetch there list of active rentals of there own userid only.
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/active-rentals/users/{userId}")
    public ResponseEntity<List<RentalResponseDto>> getActiveRentals(@PathVariable("userId") Long userId){
        List<Rental> rentals = rentalService.getActiveRentalsByUser(userId);
        List<RentalResponseDto> responses = rentals.stream()
                                            .map(r->RentalMapper.converToDto(r))
                                            .toList();
            
        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }

}
