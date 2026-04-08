package com.farmnexus.dto;

import com.farmnexus.model.Sector;

import java.time.LocalDateTime;

public class SectorResponse {

    private String id;
    private String sector;
    private String opportunity;
    private String impact;
    private LocalDateTime createdAt;

    // Constructors
    public SectorResponse() {
    }

    public SectorResponse(Sector sector) {
        this.id = sector.getId();
        this.sector = sector.getSector();
        this.opportunity = sector.getOpportunity();
        this.impact = sector.getImpact();
        this.createdAt = sector.getCreatedAt();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getOpportunity() {
        return opportunity;
    }

    public void setOpportunity(String opportunity) {
        this.opportunity = opportunity;
    }

    public String getImpact() {
        return impact;
    }

    public void setImpact(String impact) {
        this.impact = impact;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}