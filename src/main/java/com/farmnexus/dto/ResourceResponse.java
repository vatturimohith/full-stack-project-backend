package com.farmnexus.dto;

import com.farmnexus.model.Resource;

import java.time.LocalDateTime;
import java.util.List;

public class ResourceResponse {

    private String id;
    private String title;
    private String type;
    private String provider;
    private String content;
    private List<String> audience;
    private String createdByUserId;
    private String createdByRole;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public ResourceResponse() {
    }

    public ResourceResponse(Resource resource) {
        this.id = resource.getId();
        this.title = resource.getTitle();
        this.type = resource.getType();
        this.provider = resource.getProvider();
        this.content = resource.getContent();
        this.audience = resource.getAudience();
        this.createdByUserId = resource.getCreatedByUserId();
        this.createdByRole = resource.getCreatedByRole();
        this.createdAt = resource.getCreatedAt();
        this.updatedAt = resource.getUpdatedAt();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<String> getAudience() {
        return audience;
    }

    public void setAudience(List<String> audience) {
        this.audience = audience;
    }

    public String getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(String createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    public String getCreatedByRole() {
        return createdByRole;
    }

    public void setCreatedByRole(String createdByRole) {
        this.createdByRole = createdByRole;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}