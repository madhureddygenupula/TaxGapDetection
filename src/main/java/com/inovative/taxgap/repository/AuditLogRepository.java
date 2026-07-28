package com.inovative.taxgap.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inovative.taxgap.entity.AuditLog;
import com.inovative.taxgap.eums.EventType;



@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByEventType(EventType eventType);

}
