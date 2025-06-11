package com.crio.rent_read.Service;

import java.util.List;
import com.crio.rent_read.Entity.Rental;

public interface RentalService {
    Rental rentBook(Long userId, Long bookId);
    void returnBook(Long rentalId);
    List<Rental> getActiveRentalsByUser(Long userId);
}
