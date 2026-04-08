package com.farmnexus.controller;

import com.farmnexus.dto.ErrorResponse;
import com.farmnexus.dto.ResourceRequest;
import com.farmnexus.dto.ResourceResponse;
import com.farmnexus.model.User;
import com.farmnexus.service.ResourceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @GetMapping
    public ResponseEntity<List<ResourceResponse>> getResources(
            @RequestParam(required = false) String search,
            @AuthenticationPrincipal User user) {
        String userRole = user.getRole().name().toLowerCase();
        List<ResourceResponse> resources = resourceService.getResources(search, userRole);
        return ResponseEntity.ok(resources);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('EXPERT')")
    public ResponseEntity<?> createResource(
            @Valid @RequestBody ResourceRequest request,
            @AuthenticationPrincipal User user) {
        try {
            ResourceResponse response = resourceService.createResource(request, user);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EXPERT')")
    public ResponseEntity<?> updateResource(
            @PathVariable String id,
            @RequestBody ResourceRequest request,
            @AuthenticationPrincipal User user) {
        try {
            ResourceResponse response = resourceService.updateResource(id, request, user);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteResource(
            @PathVariable String id,
            @AuthenticationPrincipal User user) {
        try {
            resourceService.deleteResource(id, user);
            return ResponseEntity.ok().body("{\"message\": \"Resource deleted\"}");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
}