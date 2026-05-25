package com.example.compliance.service;

import com.example.compliance.model.RuleContext;
import com.example.compliance.model.Violation;

import java.util.List;

public interface RuleEngine {

    List<Violation> evaluate(RuleContext context);
}