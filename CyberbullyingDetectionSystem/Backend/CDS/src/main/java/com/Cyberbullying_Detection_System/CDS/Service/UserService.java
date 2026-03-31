package com.Cyberbullying_Detection_System.CDS.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Cyberbullying_Detection_System.CDS.Model.User;
import com.Cyberbullying_Detection_System.CDS.Repositories.UserRepositories;

@Service
public class UserService {

    @Autowired
    private UserRepositories userRepositories;

    public User saveUser(User user) {
        return userRepositories.save(user);
    }

    public Optional<User> getByEmail(String email) {
        return userRepositories.findByEmail(email);
    }

    public Optional<User> login(String name, String email, String password) {
        return userRepositories.findByNameAndEmailAndPassword(name, email, password);
    }
}