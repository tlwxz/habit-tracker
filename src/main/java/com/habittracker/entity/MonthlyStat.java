// 创建 WeeklyStat.java 文件
package com.habittracker.entity;

import java.util.List;

public class MonthlyStat {
    private List<String> labels;
    private List<Integer> data;

    public MonthlyStat(List<String> labels, List<Integer> data) {
        this.labels = labels;
        this.data = data;
    }


    // getter 和 setter 方法
    public List<String> getLabels() { return labels; }
    public void setLabels(List<String> labels) { this.labels = labels; }
    public List<Integer> getData() { return data; }
    public void setData(List<Integer> data) { this.data = data; }
}
