package com.example.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "recommendation")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recId;

    @Column(nullable = false)
    private Long customerId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "recommendation_item",
            joinColumns = @JoinColumn(name = "rec_id")
    )
    @Column(name = "sku")
    private List<String> skuList;

    @Column
    private LocalDateTime generatedAt;

    public Recommendation() {}

    public Recommendation(Long recId, Long customerId,
                          List<String> skuList, LocalDateTime generatedAt) {
        this.recId = recId;
        this.customerId = customerId;
        this.skuList = skuList;
        this.generatedAt = generatedAt;
    }

    public Long getRecId() { return recId; }
    public void setRecId(Long recId) { this.recId = recId; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public List<String> getSkuList() { return skuList; }
    public void setSkuList(List<String> skuList) { this.skuList = skuList; }

    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    @Override
    public String toString() {
        return "Recommendation [recId=" + recId +
                ", customerId=" + customerId +
                ", skuList=" + skuList +
                ", generatedAt=" + generatedAt + "]";
    }
}