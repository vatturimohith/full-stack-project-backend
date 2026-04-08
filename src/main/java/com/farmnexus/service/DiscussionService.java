package com.farmnexus.service;

import com.farmnexus.dto.DiscussionRequest;
import com.farmnexus.dto.DiscussionResponse;
import com.farmnexus.dto.ReportRequest;
import com.farmnexus.dto.ReportResponse;
import com.farmnexus.model.Discussion;
import com.farmnexus.model.Report;
import com.farmnexus.model.User;
import com.farmnexus.repository.DiscussionRepository;
import com.farmnexus.repository.ReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DiscussionService {

    @Autowired
    private DiscussionRepository discussionRepository;

    @Autowired
    private ReportRepository reportRepository;

    public List<DiscussionResponse> getDiscussions(int limit) {
        List<Discussion> discussions = discussionRepository.findAll(
                Sort.by(Sort.Direction.DESC, "createdAt")
        );

        return discussions.stream()
                .limit(limit)
                .map(DiscussionResponse::new)
                .collect(Collectors.toList());
    }

    public DiscussionResponse createDiscussion(DiscussionRequest request, User user) {
        if (request.getText() == null || request.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Discussion text is required");
        }

        if (request.getText().length() > 1000) {
            throw new IllegalArgumentException("Discussion is too long");
        }

        Discussion discussion = new Discussion();
        discussion.setId("disc-" + UUID.randomUUID());
        discussion.setAuthorId(user.getId());
        discussion.setAuthorName(user.getName());
        discussion.setRole(user.getRole().name().toLowerCase());
        discussion.setText(request.getText().trim());
        discussion.setCreatedAt(LocalDateTime.now());

        Discussion saved = discussionRepository.save(discussion);
        return new DiscussionResponse(saved);
    }

    public void deleteDiscussion(String id, User user) {
        Discussion discussion = discussionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Discussion not found"));

        boolean isAdmin = "admin".equals(user.getRole().name().toLowerCase());
        boolean isAuthor = discussion.getAuthorId().equals(user.getId());

        if (!isAdmin && !isAuthor) {
            throw new IllegalArgumentException("You can delete only your own discussion");
        }

        discussionRepository.delete(discussion);
    }

    public ReportResponse reportDiscussion(String discussionId, ReportRequest request, User user) {
        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() -> new IllegalArgumentException("Discussion not found"));

        if (request.getReason() == null || request.getReason().trim().isEmpty()) {
            throw new IllegalArgumentException("Report reason is required");
        }

        Report report = new Report();
        report.setId("rep-" + UUID.randomUUID());
        report.setDiscussionId(discussionId);
        report.setReportedByUserId(user.getId());
        report.setReason(request.getReason().trim());
        report.setStatus("open");
        report.setCreatedAt(LocalDateTime.now());

        Report saved = reportRepository.save(report);
        return new ReportResponse(saved);
    }

    public List<ReportResponse> getReports() {
        return reportRepository.findAll().stream()
                .map(ReportResponse::new)
                .collect(Collectors.toList());
    }

    public ReportResponse updateReportStatus(String id, String status) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        if (!List.of("open", "resolved", "rejected").contains(status)) {
            throw new IllegalArgumentException("Status must be open, resolved, or rejected");
        }

        report.setStatus(status);
        report.setUpdatedAt(LocalDateTime.now());

        Report saved = reportRepository.save(report);
        return new ReportResponse(saved);
    }
}