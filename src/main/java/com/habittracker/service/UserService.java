package com.habittracker.service;

import com.habittracker.entity.BehaviorRecord;
import com.habittracker.entity.User;
import com.habittracker.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
    }

    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    public User findById(Long id) {
        return userMapper.findById(id);
    }

    public void updateAvatar(Long userId, String avatarPath) {
        userMapper.updateAvatar(userId, avatarPath);
    }

    /* 全部返回 int */
    public int getUserCount() {
        return userMapper.countAll();
    }

    public int getTodayActiveUsers() {
        return userMapper.countActiveToday();
    }

    public int weeklyCount(Long userId) {
        return userMapper.countInWeek(userId);
    }

    public int monthlyCount(Long userId) {
        return userMapper.countInMonth(userId);
    }

    public void updateUserInfo(Long userId, String name, String email, String phone) {
        userMapper.updateUserInfo(userId, email, phone);
    }

    public int achievementCount(Long userId) {
        return userMapper.achievementCount(userId);
    }

    public List<BehaviorRecord> recentRecords(Long userId, int limit) {
        return userMapper.findRecentRecords(userId, limit);
    }

    public List<User> getMostActiveUsers(int limit) {
        return userMapper.findMostActiveUsers(limit);
    }

    /* ✅ 改成 List 与 Mapper 保持一致 */
    public List<Map<String, Integer>> getActivityStatistics() {
        return userMapper.activityStatistics();
    }

    public List<Map<String,Object>> getActiveUsers(int limit) {
        return userMapper.findActiveUsers(limit);
    }

    public void updatePassword(Long userId, String newPassword) {
        userMapper.updatePassword(userId, newPassword);
    }
}