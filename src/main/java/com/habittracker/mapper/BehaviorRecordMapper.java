package com.habittracker.mapper;

import com.habittracker.entity.BehaviorRecord;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface BehaviorRecordMapper {

    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(BehaviorRecord record);

    List<BehaviorRecord> findByUserId(Long userId);

    int countByUserAndTypeAfterDate(@Param("userId") Long userId,
                                    @Param("behaviorTypeId") Long behaviorTypeId,
                                    @Param("startDate") LocalDate startDate);

    BigDecimal sumQuantityByUserAndType(@Param("userId") Long userId,
                                        @Param("behaviorTypeId") Long behaviorTypeId);

    int countDistinctDaysByUserAndType(@Param("userId") Long userId,
                                       @Param("behaviorTypeId") Long behaviorTypeId);

    long countAll();

    /* 统一：都返回 Map<String,Object>，方便 Date→天数转换 */
    Map<String, Object> weeklyStat(@Param("userId") Long userId);

    Map<String, Object> monthlyStat(@Param("userId") Long userId);

    int countByUserAndType(@Param("userId") Long userId,
                           @Param("behaviorTypeId") Long behaviorTypeId);

    int countByBehaviorTypeId(Long id); // 新增方法
}
