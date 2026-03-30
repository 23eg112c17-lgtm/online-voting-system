package com.voting.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.voting.model.User;
import com.voting.repository.UserRepository;

@Service
public class UserService {

    private UserRepository repo = new UserRepository();

    public void registerUser(User user) {
        repo.save(user);
    }

    public List<User> getUsers() {
        return repo.findAll();
    }
}