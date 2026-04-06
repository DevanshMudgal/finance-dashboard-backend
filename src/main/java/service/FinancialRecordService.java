package com.finance.finance_dashboard.service;

import com.finance.finance_dashboard.model.FinancialRecord;
import com.finance.finance_dashboard.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository repository;

    public FinancialRecordService(FinancialRecordRepository repository) {
        this.repository = repository;
    }

    // Get all records
    public List<FinancialRecord> getAllRecords() {
        return repository.findAll();
    }

    // Create record with validation
    public FinancialRecord createRecord(FinancialRecord record) {

        //  Validation
        if (record.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }

        if (record.getType() == null) {
            throw new RuntimeException("Type is required");
        }

        return repository.save(record);
    }

    //  Delete record
    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }

    //  Filter by type
    public List<FinancialRecord> getByType(String type) {
        return repository.findByType(type);
    }

    //  Total Income
    public double getTotalIncome() {
        return repository.findAll().stream()
                .filter(r -> r.getType().toString().equals("INCOME"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    //  Total Expense
    public double getTotalExpense() {
        return repository.findAll().stream()
                .filter(r -> r.getType().toString().equals("EXPENSE"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    //  Net Balance
    public double getNetBalance() {
        return getTotalIncome() - getTotalExpense();
    }
}