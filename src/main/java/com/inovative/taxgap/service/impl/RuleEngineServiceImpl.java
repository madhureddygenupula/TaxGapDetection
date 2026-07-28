package com.inovative.taxgap.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inovative.taxgap.entity.Transaction;
import com.inovative.taxgap.rules.Rule;
import com.inovative.taxgap.service.RuleEngineService;

@Service
public class RuleEngineServiceImpl implements RuleEngineService {

    @Autowired
    private List<Rule> rules;

    @Override
    public void executeRules(Transaction transaction) {

        for (Rule rule : rules) {

            boolean violated = rule.execute(transaction);

            if (violated) {

                System.out.println("Rule Name : " + rule.getRuleName());

                System.out.println("Message : " + rule.getMessage());

            }

        }

    }

}
