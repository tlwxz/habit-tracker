package com.habittracker.mapper;

import com.habittracker.entity.Achievement;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AchievementMapper {


    void insert(Achievement achievement);

    List<Achievement> findAll();

    Achievement findById(Long id);

    void update(Achievement achievement);

    void delete(Long id);

    List<Achievement> findByIds(@Param("ids") List<Long> ids);

    long countAll();

    /**
     * 统计用户已获得成就数量
     * @param userId 用户ID
     * @return 已获得成就数量
     */
    @Select("SELECT COUNT(*) FROM user_achievements WHERE user_id = #{userId}")
    int countEarnedAchievements(Long userId);
}
