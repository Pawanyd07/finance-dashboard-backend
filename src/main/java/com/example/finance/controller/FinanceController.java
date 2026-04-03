package com.example.finance.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance.entity.FinanceRecord;
import com.example.finance.service.FinanceService;

@RestController
@RequestMapping("/finance")
public class FinanceController {

    @Autowired
    private FinanceService service;

    @PostMapping
    public FinanceRecord add(
        @RequestBody FinanceRecord record,
        @RequestHeader("role") String role
    ) {
        return service.addRecord(record, role);
    }

    @GetMapping
    public List<FinanceRecord> getAll() {
        return service.getAll();
    }
    
    @GetMapping("/summary")
    public Map<String, Double> getSummary(
    @RequestHeader("role") String role
    ) {
    // Optional: restrict access
    if (role.equals("VIEWER")) {
        throw new RuntimeException("Access Denied");
    }

    return service.getSummary();
    }

    @GetMapping("/filter")
    public List<FinanceRecord> filter(
    @RequestParam(required = false) String type,
    @RequestParam(required = false) String category,
    @RequestParam(required = false) String date
    ) {
    LocalDate parsedDate = (date != null) ? LocalDate.parse(date) : null;

    return service.filterRecords(type, category, parsedDate);
    }
}
