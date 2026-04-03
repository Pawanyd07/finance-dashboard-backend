package com.example.finance.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.finance.entity.FinanceRecord;
import com.example.finance.exception.CustomException;
import com.example.finance.repository.FinanceRepository;

@Service
public class FinanceService {

    @Autowired
    private FinanceRepository repo;

    public FinanceRecord addRecord(FinanceRecord record, String role) {
        if (!role.equals("ADMIN")) {
            throw new CustomException("Only ADMIN can add records");
        }
        return repo.save(record);
    }

    public List<FinanceRecord> getAll() {
        return repo.findAll();
    }



    public Map<String, Double> getSummary() {
    List<FinanceRecord> list = repo.findAll();

    double income = list.stream()
        .filter(r -> r.getType().equals("INCOME"))
        .mapToDouble(FinanceRecord::getAmount)
        .sum();

    double expense = list.stream()
        .filter(r -> r.getType().equals("EXPENSE"))
        .mapToDouble(FinanceRecord::getAmount)
        .sum();

    Map<String, Double> result = new HashMap<>();
    result.put("income", income);
    result.put("expense", expense);
    result.put("balance", income - expense);

    return result;
}


public List<FinanceRecord> filterRecords(String type, String category, LocalDate date) {

    if (type != null) {
        return repo.findByType(type);
    }

    if (category != null) {
        return repo.findByCategory(category);
    }

    if (date != null) {
        return repo.findByDate(date);
    }

    return repo.findAll();
}


}