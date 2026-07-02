package com.habittracker.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    public static final DateTimeFormatter MM_DD = DateTimeFormatter.ofPattern("MM-dd");

    /** 获取本周第一天（周一） */
    public static LocalDate getFirstDayOfWeek() {
        return LocalDate.now().with(java.time.DayOfWeek.MONDAY);
    }

    /** 获取本月第一天 */
    public static LocalDate getFirstDayOfMonth() {
        return LocalDate.now().withDayOfMonth(1);
    }

    /** LocalDate -> MM-dd 字符串 */
    public static String formatMmDd(LocalDate date) {
        return date == null ? "" : date.format(MM_DD);
    }
}