package com.habittracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeeklyStatDTO {

    private Long   behaviorTypeId; // 行为类型主键
    private String behaviorTypeName;
    private String icon;
    private String unit;

    private int totalCount;        // 本周总次数
    private int totalDays;         // 本周打卡天数
    private double avgQuantity;    // 平均数量（如平均阅读页数）
}