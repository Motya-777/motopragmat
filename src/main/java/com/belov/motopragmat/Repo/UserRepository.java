package com.belov.motopragmat.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.belov.motopragmat.Model.User;


public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);

    User findByUsername(String username);
}
