// BehaviorRecord.java
package com.habittracker.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BehaviorRecord {
    private Long id;
    private Long userId;
    private Long behaviorTypeId;
    private BigDecimal quantity;
    private String unit;
    private String description;
    private String imageProof;
    private LocalDate recordDate;
    private LocalDateTime createdAt;

    // ===== 连表查询冗余字段 =====
    private BehaviorType behaviorType; // 非 DB 字段，MyBatis 关联查询时填充

    /* ===== Getter/Setter ===== */
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getBehaviorTypeId() { return behaviorTypeId; }
    public void setBehaviorTypeId(Long behaviorTypeId) { this.behaviorTypeId = behaviorTypeId; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageProof() { return imageProof; }
    public void setImageProof(String imageProof) { this.imageProof = imageProof; }

    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public BehaviorType getBehaviorType() { return behaviorType; }
    public void setBehaviorType(BehaviorType behaviorType) { this.behaviorType = behaviorType; }
}
