package com.farmnexus.dto;

import com.farmnexus.model.Discussion;

import java.time.LocalDateTime;

public class DiscussionResponse {

    private String id;
    private String authorId;
    private String authorName;
    private String role;
    private String text;
    private LocalDateTime createdAt;

    // Constructors
    public DiscussionResponse() {
    }

    public DiscussionResponse(Discussion discussion) {
        this.id = discussion.getId();
        this.authorId = discussion.getAuthorId();
        this.authorName = discussion.getAuthorName();
        this.role = discussion.getRole();
        this.text = discussion.getText();
        this.createdAt = discussion.getCreatedAt();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}