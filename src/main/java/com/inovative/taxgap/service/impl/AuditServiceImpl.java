package com.inovative.taxgap.service.impl;


import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inovative.taxgap.entity.AuditLog;
import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.EventType;
import com.inovative.taxgap.repository.AuditLogRepository;
import com.inovative.taxgap.service.AuditService;



@Service
public class AuditServiceImpl implements AuditService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public void saveAuditLog(Transaction transaction,
                             EventType eventType,
                             String detailJson) {

        AuditLog auditLog = new AuditLog();

        auditLog.setTransaction(transaction);
        auditLog.setEventType(eventType);
        auditLog.setDetailJson(detailJson);
        auditLog.setTimestamp(LocalDateTime.now());

        auditLogRepository.save(auditLog);
    }
}