package com.habittracker.mapper;

import com.habittracker.entity.BehaviorType;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface BehaviorTypeMapper {

    void insert(BehaviorType type);

    List<BehaviorType> findAll();

    BehaviorType findById(Long id);

    void update(BehaviorType type);

    void delete(Long id);
}
