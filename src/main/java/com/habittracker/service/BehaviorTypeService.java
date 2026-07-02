package com.habittracker.service;

import com.habittracker.entity.BehaviorType;
import com.habittracker.mapper.BehaviorTypeMapper;
import com.habittracker.mapper.BehaviorRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BehaviorTypeService {

    @Autowired
    private BehaviorTypeMapper behaviorTypeMapper;

    @Autowired
    private BehaviorRecordMapper behaviorRecordMapper; // 注入打卡记录 Mapper

    public boolean canDeleteType(Long id) {
        int count = behaviorRecordMapper.countByBehaviorTypeId(id);
        return count == 0;
    }

    public void deleteType(Long id) {
        if (!canDeleteType(id)) {
            throw new RuntimeException("该行为类型已被使用，无法删除");
        }
        behaviorTypeMapper.delete(id);
    }

    public List<BehaviorType> getAllTypes() {
        return behaviorTypeMapper.findAll();
    }

    public void addType(BehaviorType type) {
        behaviorTypeMapper.insert(type);
    }

    public void updateType(BehaviorType type) {
        behaviorTypeMapper.update(type);
    }

    public BehaviorType findById(Long id) {
        return behaviorTypeMapper.findById(id);
    }

    public List<BehaviorType> list() {
        return behaviorTypeMapper.findAll();
    }
}
