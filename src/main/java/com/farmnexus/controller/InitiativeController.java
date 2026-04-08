package com.farmnexus.controller;

import com.farmnexus.dto.ErrorResponse;
import com.farmnexus.dto.InitiativeRequest;
import com.farmnexus.dto.InitiativeResponse;
import com.farmnexus.model.User;
import com.farmnexus.service.InitiativeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/initiatives")
public class InitiativeController {

    @Autowired
    private InitiativeService initiativeService;

    @GetMapping
    public ResponseEntity<List<InitiativeResponse>> getInitiatives(
            @AuthenticationPrincipal User user) {
        List<InitiativeResponse> initiatives = initiativeService.getInitiatives(user.getId());
        return ResponseEntity.ok(initiatives);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('EXPERT')")
    public ResponseEntity<?> createInitiative(
            @Valid @RequestBody InitiativeRequest request,
            @AuthenticationPrincipal User user) {
        try {
            InitiativeResponse response = initiativeService.createInitiative(request, user);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping("/{id}/join")
    public ResponseEntity<?> joinInitiative(
            @PathVariable String id,
            @AuthenticationPrincipal User user) {
        try {
            initiativeService.joinInitiative(id, user.getId());
            return ResponseEntity.ok().body("{\"message\": \"Joined initiative\"}");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}/join")
    public ResponseEntity<?> leaveInitiative(
            @PathVariable String id,
            @AuthenticationPrincipal User user) {
        try {
            initiativeService.leaveInitiative(id, user.getId());
            return ResponseEntity.ok().body("{\"message\": \"Left initiative\"}");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
}