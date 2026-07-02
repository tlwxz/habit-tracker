package com.habittracker.entity;

import java.time.LocalDateTime;

public class Achievement {
    private Long id;
    private String name;
    private String description;
    private String icon;            // 成就图标路径
    private String requirementType; // 统计维度：COUNT / DAYS / QUANTITY
    private Integer requirementValue; // 达到多少值触发
    private Long behaviorTypeId;    // 关联的行为类型ID
    private String rarity;          // 普通、稀有、史诗、传说
    private LocalDateTime createdAt;





    // 新增字段：是否已获得
    private boolean earned;

    // getter/setter...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getRequirementType() { return requirementType; }
    public void setRequirementType(String requirementType) { this.requirementType = requirementType; }

    public Integer getRequirementValue() { return requirementValue; }
    public void setRequirementValue(Integer requirementValue) { this.requirementValue = requirementValue; }

    public Long getBehaviorTypeId() { return behaviorTypeId; }
    public void setBehaviorTypeId(Long behaviorTypeId) { this.behaviorTypeId = behaviorTypeId; }

    public String getRarity() { return rarity; }
    public void setRarity(String rarity) { this.rarity = rarity; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isEarned() { return earned; }
    public void setEarned(boolean earned) { this.earned = earned; }
}
