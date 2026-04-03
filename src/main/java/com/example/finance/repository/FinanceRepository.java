package com.example.finance.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.finance.entity.FinanceRecord;

public interface FinanceRepository extends JpaRepository<FinanceRecord, Long> {

    List<FinanceRecord> findByType(String type);

    List<FinanceRecord> findByCategory(String category);

    List<FinanceRecord> findByDate(LocalDate date);
}