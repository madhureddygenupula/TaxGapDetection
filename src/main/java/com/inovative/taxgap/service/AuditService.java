package com.inovative.taxgap.service;

import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.eums.EventType;

public interface AuditService {

    void saveAuditLog(Transaction transaction,
                      EventType eventType,
                      String detailJson);

}