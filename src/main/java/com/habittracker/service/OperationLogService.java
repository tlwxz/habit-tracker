package com.habittracker.service;

import com.habittracker.entity.OperationLog;
import com.habittracker.mapper.OperationLogMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperationLogService {

    @Autowired
    private OperationLogMapper operationLogMapper;

    public void logOperation(Long adminId, String opType, String desc, String ip) {
        OperationLog log = new OperationLog();
        log.setAdminId(adminId);
        log.setOperationType(opType);
        log.setOperationDesc(desc);
        log.setIpAddress(ip);
        operationLogMapper.insert(log);
    }

    public List<OperationLog> getRecentLogs(int limit) {
        return operationLogMapper.findRecent(limit);
    }
}