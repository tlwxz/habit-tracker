package com.habittracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyStatDTO {

    private Long   behaviorTypeId;
    private String behaviorTypeName;
    private String icon;
    private String unit;

    private int totalCount;        // 本月总次数
    private int totalDays;         // 本月打卡天数
    private double sumQuantity;    // 本月总量（如阅读总页数）
}