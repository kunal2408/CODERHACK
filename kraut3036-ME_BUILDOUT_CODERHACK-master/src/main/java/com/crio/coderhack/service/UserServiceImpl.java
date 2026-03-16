package com.crio.coderhack.service;

import com.crio.coderhack.entity.Badge;
import com.crio.coderhack.entity.User;
import com.crio.coderhack.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(String userId, String username) {
        User user = new User(userId, username);
        return userRepository.save(user);
    }

    @Override
    public User fetchUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public List<User> fetchAllUsersSortedByScore() {
        List<User> users = userRepository.findAll();
        users.sort(Comparator.comparingInt(User::getScore));
        return users;
    }

    @Override
    public User updateUserScore(String userId, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Invalid score value");
        }

        User user = fetchUserById(userId);
        user.setScore(score);
        user.setBadges(assignBadges(score));

        return userRepository.save(user);
    }

    @Override
    public void removeUser(String userId) {
        User user = fetchUserById(userId);
        userRepository.delete(user);
    }

    private Set<Badge> assignBadges(int score) {
        Set<Badge> badgeSet = new HashSet<>();

        if (score >= 1) {
            badgeSet.add(Badge.CODE_NINJA);
        }
        if (score >= 30) {
            badgeSet.add(Badge.CODE_CHAMP);
        }
        if (score >= 60) {
            badgeSet.add(Badge.CODE_MASTER);
        }

        return badgeSet;
    }
}
