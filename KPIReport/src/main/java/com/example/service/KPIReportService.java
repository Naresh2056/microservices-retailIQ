package com.example.service;

import com.example.entity.KPIReport;
import com.example.exception.KPIReportListEmptyException;
import com.example.exception.KPIReportNotFoundException;
import com.example.repository.KPIReportRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class KPIReportService {

    @Autowired
    private KPIReportRepository kpiReportRepository;

    // ✅ SAVE
    public KPIReport save(KPIReport report) {

        if (report.getScope() == null || report.getScope().isEmpty()) {
            throw new RuntimeException("Scope is required");
        }

        return kpiReportRepository.save(report); // ✅ date handled by entity
    }

    // ✅ UPDATE
    public KPIReport update(KPIReport report) {

        KPIReport existing = kpiReportRepository.findById(report.getReportId())
                .orElseThrow(() -> new KPIReportNotFoundException("KPIReport not found"));

        existing.setScope(report.getScope());
        existing.setMetrics(report.getMetrics());

        return kpiReportRepository.save(existing);
    }

    // ✅ GET BY ID
    public KPIReport getById(Long id) {
        return kpiReportRepository.findById(id)
                .orElseThrow(() -> new KPIReportNotFoundException("KPIReport not found with id: " + id));
    }

    // ✅ GET ALL
    public List<KPIReport> getAll() {

        List<KPIReport> list = kpiReportRepository.findAll();

        if (list.isEmpty()) {
            throw new KPIReportListEmptyException("No KPI reports found");
        }

        return list;
    }

    // ✅ PAGINATION
    public Page<KPIReport> getKPIReportsWithPagination(Pageable pageable) {
        return kpiReportRepository.findAll(pageable);
    }

    // ✅ DELETE
    public KPIReport delete(Long id) {

        KPIReport report = kpiReportRepository.findById(id)
                .orElseThrow(() -> new KPIReportNotFoundException("KPIReport not found with id: " + id));

        kpiReportRepository.delete(report);

        return report;
    }
}