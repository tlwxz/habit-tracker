package com.habittracker.entity;

import java.time.LocalDateTime;

public class UserAchievement {
    private Long id;
    private Long userId;
    private Long achievementId;
    private LocalDateTime earnedAt;

    /* ===== 连表冗余 ===== */
    private Achievement achievement; // MyBatis 关联查询时填充

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getAchievementId() { return achievementId; }
    public void setAchievementId(Long achievementId) { this.achievementId = achievementId; }

    public LocalDateTime getEarnedAt() { return earnedAt; }
    public void setEarnedAt(LocalDateTime earnedAt) { this.earnedAt = earnedAt; }

    public Achievement getAchievement() { return achievement; }
    public void setAchievement(Achievement achievement) { this.achievement = achievement; }
}