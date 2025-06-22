package com.crio.rent_read.Repository;

import java.util.List;
import com.crio.rent_read.Entity.Book;
import com.crio.rent_read.Entity.Rental;
import com.crio.rent_read.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RentalRepository extends JpaRepository<Rental,Long> {
    //all active rental
    List<Rental> findByUserAndReturnDateIsNull(User user);
    //book is already taken
    boolean existsByBookAndReturnDateIsNull(Book book);
    //limit a user from taikng more than two books
    int countByUserAndReturnDateIsNull(User user);
    //delete rentals when book is deleted 
    void deleteByBook(Book book);

}
