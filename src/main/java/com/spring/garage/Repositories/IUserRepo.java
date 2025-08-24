package com.spring.garage.Repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.garage.Models.User;


public interface IUserRepo extends JpaRepository<User,UUID> {

    Optional<User> findByUsername(String username);

}
