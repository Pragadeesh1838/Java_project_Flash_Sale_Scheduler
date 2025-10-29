package com.flashsale.repository;

import com.flashsale.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional; // <-- Make sure this import is present

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // --- THIS METHOD MUST BE EXACTLY LIKE THIS ---
    Optional<User> findByEmail(String email);
    // --- It needs to return Optional<User> ---

}