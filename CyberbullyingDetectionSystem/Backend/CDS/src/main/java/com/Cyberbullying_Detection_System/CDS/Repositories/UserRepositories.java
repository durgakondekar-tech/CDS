package com.Cyberbullying_Detection_System.CDS.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Cyberbullying_Detection_System.CDS.Model.User;

@Repository
public interface UserRepositories extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByNameAndEmailAndPassword(String name, String email, String password);
}