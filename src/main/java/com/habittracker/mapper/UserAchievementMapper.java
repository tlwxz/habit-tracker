package com.habittracker.mapper;

import com.habittracker.entity.UserAchievement;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserAchievementMapper {

  /*  @Insert("INSERT INTO user_achievements(user_id, achievement_id, earned_at) " +
            "VALUES(#{userId}, #{achievementId}, NOW())")*/
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(UserAchievement userAchievement);

 /*   @Select("SELECT ua.*, a.name, a.description, a.icon, a.rarity " +
            "FROM user_achievements ua " +
            "JOIN achievements a ON ua.achievement_id = a.id " +
            "WHERE ua.user_id = #{userId} " +
            "ORDER BY ua.earned_at DESC")*/
    List<UserAchievement> findByUserId(Long userId);

 /*   @Select("SELECT COUNT(*) FROM user_achievements " +
            "WHERE user_id = #{userId} AND achievement_id = #{achievementId}")*/
    boolean exists(@Param("userId") Long userId, @Param("achievementId") Long achievementId);

 //   @Select("SELECT COUNT(*) FROM user_achievements WHERE user_id = #{userId}")
    int countByUser(Long userId);
}