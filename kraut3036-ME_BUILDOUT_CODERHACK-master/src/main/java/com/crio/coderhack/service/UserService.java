package com.crio.coderhack.service;

import com.crio.coderhack.entity.User;

import java.util.List;

public interface UserService {

    User registerUser(String userId, String username);

    User fetchUserById(String userId);

    List<User> fetchAllUsersSortedByScore();

    User updateUserScore(String userId, int score);

    void removeUser(String userId);
}
