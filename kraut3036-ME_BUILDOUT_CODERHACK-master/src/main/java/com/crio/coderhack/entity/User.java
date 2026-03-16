package com.crio.coderhack.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashSet;
import java.util.Set;

@Document(collection = "users")
public class User {

    @Id
    private String userId;

    private String username;

    private int score;

    private Set<Badge> badges = new HashSet<>();

    public User() {}

    public User(String userId, String username) {
        this.userId = userId;
        this.username = username;
        this.score = 0;
        this.badges = new HashSet<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }

    public Set<Badge> getBadges() {
        return badges;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setBadges(Set<Badge> badges) {
        this.badges = badges;
    }
}
