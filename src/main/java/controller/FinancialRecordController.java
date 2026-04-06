package com.finance.finance_dashboard.controller;

import com.finance.finance_dashboard.model.FinancialRecord;
import com.finance.finance_dashboard.model.RecordType;
import com.finance.finance_dashboard.service.FinancialRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    private final FinancialRecordService service;

    public FinancialRecordController(FinancialRecordService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAllRecords();
    }

    // CREATE
    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord record) {
        return service.createRecord(record);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteRecord(id);
    }


    @GetMapping("/type/{type}")
    public List<FinancialRecord> getByType(@PathVariable RecordType type) {
        return service.getByType(type);
    }

    // SUMMARY
    @GetMapping("/summary")
    public Map<String, Double> getSummary() {
        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", service.getTotalIncome());
        summary.put("totalExpense", service.getTotalExpense());
        summary.put("netBalance", service.getNetBalance());
        return summary;
    }
}