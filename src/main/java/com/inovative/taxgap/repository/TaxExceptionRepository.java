package com.inovative.taxgap.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inovative.taxgap.entity.TaxException;
import com.inovative.taxgap.eums.Severity;

@Repository
public interface TaxExceptionRepository extends JpaRepository<TaxException, Long> {

    List<TaxException> findByCustomerId(String customerId);

    List<TaxException> findBySeverity(Severity severity);

    List<TaxException> findByRuleName(String ruleName);

}
