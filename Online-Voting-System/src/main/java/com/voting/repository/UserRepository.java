package com.voting.repository;

import java.util.ArrayList;
import java.util.List;

import com.voting.model.User;

public class UserRepository {

    private static List<User> users = new ArrayList<>();

    public void save(User user) {
        users.add(user);
    }

    public List<User> findAll() {
        return users;
    }
}