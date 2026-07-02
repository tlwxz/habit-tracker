package com.habittracker.entity;

import java.time.LocalDateTime;

public class BehaviorType {
    private Long id;
    private String name;
    private String description;
    private String icon;       // 图标路径或类名
    private String unit;       // 单位：页、分钟、杯…
    private LocalDateTime createdAt;

    /* ===== 以下均为 Getter/Setter ===== */
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}