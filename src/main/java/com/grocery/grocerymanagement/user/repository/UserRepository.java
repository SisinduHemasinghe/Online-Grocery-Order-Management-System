package com.grocery.grocerymanagement.user.repository;

import com.grocery.grocerymanagement.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findByStaffId(String staffId);

    boolean existsByStaffId(String staffId);
}