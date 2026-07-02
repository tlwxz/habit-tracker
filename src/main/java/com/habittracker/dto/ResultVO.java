package com.habittracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultVO<T> {

    private Integer code;   // 0=成功，1=失败
    private String  msg;    // 提示信息
    private T       data;   // 业务数据

    public static <T> ResultVO<T> ok() {
        return new ResultVO<>(0, "success", null);
    }

    public static <T> ResultVO<T> ok(T data) {
        return new ResultVO<>(0, "success", data);
    }

    public static <T> ResultVO<T> ok(String msg, T data) {
        return new ResultVO<>(0, msg, data);
    }

    public static <T> ResultVO<T> fail(String msg) {
        return new ResultVO<>(1, msg, null);
    }
}