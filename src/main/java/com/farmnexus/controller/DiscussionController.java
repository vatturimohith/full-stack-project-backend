package com.farmnexus.controller;

import com.farmnexus.dto.DiscussionRequest;
import com.farmnexus.dto.DiscussionResponse;
import com.farmnexus.dto.ErrorResponse;
import com.farmnexus.dto.ReportRequest;
import com.farmnexus.dto.ReportResponse;
import com.farmnexus.model.User;
import com.farmnexus.service.DiscussionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/discussions")
public class DiscussionController {

    @Autowired
    private DiscussionService discussionService;

    @GetMapping
    public ResponseEntity<List<DiscussionResponse>> getDiscussions(
            @RequestParam(defaultValue = "50") int limit) {
        List<DiscussionResponse> discussions = discussionService.getDiscussions(limit);
        return ResponseEntity.ok(discussions);
    }

    @PostMapping
    public ResponseEntity<?> createDiscussion(
            @Valid @RequestBody DiscussionRequest request,
            @AuthenticationPrincipal User user) {
        try {
            DiscussionResponse response = discussionService.createDiscussion(request, user);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDiscussion(
            @PathVariable String id,
            @AuthenticationPrincipal User user) {
        try {
            discussionService.deleteDiscussion(id, user);
            return ResponseEntity.ok().body("{\"message\": \"Discussion deleted\"}");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping("/{id}/report")
    public ResponseEntity<?> reportDiscussion(
            @PathVariable String id,
            @Valid @RequestBody ReportRequest request,
            @AuthenticationPrincipal User user) {
        try {
            ReportResponse response = discussionService.reportDiscussion(id, request, user);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
}