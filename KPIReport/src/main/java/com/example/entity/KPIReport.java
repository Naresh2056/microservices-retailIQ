package com.example.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class KPIReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    // ✅ Example: "RETURN", "INVENTORY", "OVERALL"
    private String scope;

    // ✅ Store KPI metrics as JSON string
    @Column(columnDefinition = "TEXT")
    private String metrics;

    // ✅ Auto set when record is created
    private LocalDateTime generatedDate;

    // ✅ Automatically set timestamp before saving
    @PrePersist
    public void onCreate() {
        this.generatedDate = LocalDateTime.now();
    }

    // ✅ Default Constructor
    public KPIReport() {
    }

    // ✅ Parameterized Constructor
    public KPIReport(Long reportId, String scope, String metrics, LocalDateTime generatedDate) {
        this.reportId = reportId;
        this.scope = scope;
        this.metrics = metrics;
        this.generatedDate = generatedDate;
    }

    // ✅ Getters and Setters

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getMetrics() {
        return metrics;
    }

    public void setMetrics(String metrics) {
        this.metrics = metrics;
    }

    public LocalDateTime getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }

    // ✅ Debug purpose
    @Override
    public String toString() {
        return "KPIReport [reportId=" + reportId +
                ", scope=" + scope +
                ", metrics=" + metrics +
                ", generatedDate=" + generatedDate + "]";
    }
}
