package com.example.springsecurity.Repository;

import com.example.springsecurity.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepository extends JpaRepository<User,Integer> {

    User findUserByUsername(String username);

    User findUserById(Integer id);
}
