package com.farmnexus.dto;

public class SectorRequest {

    private String sector;
    private String opportunity;
    private String impact;

    // Constructors
    public SectorRequest() {
    }

    // Getters and Setters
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
}