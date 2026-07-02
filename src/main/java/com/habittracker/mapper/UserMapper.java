package com.habittracker.mapper;

import com.habittracker.entity.BehaviorRecord;
import com.habittracker.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {

    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(User user);

    @Update("UPDATE users SET email = #{email}, phone = #{phone}, updated_at = NOW() WHERE id = #{userId}")
    void updateUserInfo(@Param("userId") Long userId,
                        @Param("email") String email,
                        @Param("phone") String phone);

    User findByUsername(String username);

    User findById(Long id);

    void updateAvatar(@Param("id") Long id, @Param("avatar") String avatar);

    int countAll();

    int countActiveToday();

    int countInWeek(@Param("userId") Long userId);

    int countInMonth(@Param("userId") Long userId);

    int achievementCount(@Param("userId") Long userId);

    List<BehaviorRecord> findRecentRecords(@Param("userId") Long userId, @Param("limit") int limit);

    List<User> findMostActiveUsers(@Param("limit") int limit);

    /* 活跃度排行：Map 列表，字段与模板完全一致 */
    List<Map<String,Object>> findActiveUsers(@Param("limit") int limit);

    /* 活跃度统计（日期维度） */
    List<Map<String, Integer>> activityStatistics();

    @Update("UPDATE users SET password = #{password}, updated_at = NOW() WHERE id = #{userId}")
    void updatePassword(@Param("userId") Long userId, @Param("password") String password);
}