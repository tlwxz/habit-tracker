package com.habittracker.mapper;

import com.habittracker.entity.OperationLog;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OperationLogMapper {

 /*   @Insert("INSERT INTO operation_logs(admin_id, operation_type, operation_desc, " +
            "ip_address, user_agent, created_at) " +
            "VALUES(#{adminId}, #{operationType}, #{operationDesc}, " +
            "#{ipAddress}, #{userAgent}, NOW())")*/
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(OperationLog log);

  //  @Select("SELECT * FROM operation_logs ORDER BY created_at DESC LIMIT #{limit}")
    List<OperationLog> findRecentLogs(int limit);

    List<OperationLog> findRecent(@Param("limit") int limit);
}