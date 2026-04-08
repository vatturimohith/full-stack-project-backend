package com.farmnexus.controller;

import com.farmnexus.dto.ErrorResponse;
import com.farmnexus.dto.ReportResponse;
import com.farmnexus.dto.UserResponse;
import com.farmnexus.model.User;
import com.farmnexus.repository.InitiativeRepository;
import com.farmnexus.repository.ReportRepository;
import com.farmnexus.repository.ResourceRepository;
import com.farmnexus.repository.UserRepository;
import com.farmnexus.service.DiscussionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ResourceRepository resourceRepository;

    @Autowired
    private InitiativeRepository initiativeRepository;

    @Autowired
    private DiscussionService discussionService;

    @GetMapping("/overview")
    public ResponseEntity<Map<String, Object>> getOverview() {
        List<User> users = userRepository.findAll();
        long resources = resourceRepository.count();
        long initiatives = initiativeRepository.count();
        long discussions = discussionService.getDiscussions(1000).size(); // Get all discussions

        // Count users by role
        Map<String, Long> usersByRole = users.stream()
                .collect(Collectors.groupingBy(
                        user -> user.getRole().name().toLowerCase(),
                        Collectors.counting()
                ));

        // Count initiative participations
        long participation = initiativeRepository.findAll().stream()
                .mapToLong(init -> init.getParticipantUserIds() != null ? init.getParticipantUserIds().size() : 0)
                .sum();

        // Count open reports
        long openReports = discussionService.getReports().stream()
                .filter(report -> "open".equals(report.getStatus()))
                .count();

        Map<String, Object> overview = new HashMap<>();
        overview.put("users", users.size());
        overview.put("usersByRole", usersByRole);
        overview.put("resources", resources);
        overview.put("sectors", 0); // TODO: implement sector count
        overview.put("initiatives", initiatives);
        overview.put("initiativeParticipations", participation);
        overview.put("discussions", discussions);
        overview.put("openReports", openReports);
        overview.put("activeSessions", 0); // TODO: implement session count

        return ResponseEntity.ok(overview);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getUsers() {
        List<UserResponse> users = userRepository.findAll().stream()
                .map(user -> new UserResponse(user, null))
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/reports")
    public ResponseEntity<List<ReportResponse>> getReports() {
        List<ReportResponse> reports = discussionService.getReports();
        return ResponseEntity.ok(reports);
    }

    @PatchMapping("/reports/{id}")
    public ResponseEntity<?> updateReportStatus(
            @PathVariable String id,
            @RequestBody Map<String, String> request) {
        try {
            String status = request.get("status");
            if (status == null) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Status is required"));
            }
            ReportResponse response = discussionService.updateReportStatus(id, status);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
}