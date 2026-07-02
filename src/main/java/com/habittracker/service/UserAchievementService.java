package com.habittracker.service;

import com.habittracker.entity.UserAchievement;
import com.habittracker.mapper.UserAchievementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAchievementService {

    @Autowired
    private UserAchievementMapper userAchievementMapper;

    public List<UserAchievement> findByUserId(Long userId) {
        return userAchievementMapper.findByUserId(userId);
    }

    public void insert(UserAchievement ua) {
        userAchievementMapper.insert(ua);
    }
}