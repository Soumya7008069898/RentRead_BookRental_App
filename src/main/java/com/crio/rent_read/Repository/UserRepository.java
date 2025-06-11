package com.crio.rent_read.Repository;

import java.util.Optional;
import com.crio.rent_read.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    //for finding user by email
    Optional<User> findByEmail(String email);
}
