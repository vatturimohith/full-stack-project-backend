package com.farmnexus.dto;

import com.farmnexus.model.Initiative;

import java.time.LocalDateTime;
import java.util.List;

public class InitiativeResponse {

    private String id;
    private String title;
    private String owner;
    private String status;
    private String goal;
    private List<String> participantUserIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int participantCount;
    private boolean joined;

    // Constructors
    public InitiativeResponse() {
    }

    public InitiativeResponse(Initiative initiative) {
        this.id = initiative.getId();
        this.title = initiative.getTitle();
        this.owner = initiative.getOwner();
        this.status = initiative.getStatus();
        this.goal = initiative.getGoal();
        this.participantUserIds = initiative.getParticipantUserIds();
        this.createdAt = initiative.getCreatedAt();
        this.updatedAt = initiative.getUpdatedAt();
        this.participantCount = initiative.getParticipantUserIds() != null ? initiative.getParticipantUserIds().size() : 0;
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

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public List<String> getParticipantUserIds() {
        return participantUserIds;
    }

    public void setParticipantUserIds(List<String> participantUserIds) {
        this.participantUserIds = participantUserIds;
        this.participantCount = participantUserIds != null ? participantUserIds.size() : 0;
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

    public int getParticipantCount() {
        return participantCount;
    }

    public void setParticipantCount(int participantCount) {
        this.participantCount = participantCount;
    }

    public boolean isJoined() {
        return joined;
    }

    public void setJoined(boolean joined) {
        this.joined = joined;
    }
}