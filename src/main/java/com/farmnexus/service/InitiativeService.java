package com.farmnexus.service;

import com.farmnexus.dto.InitiativeRequest;
import com.farmnexus.dto.InitiativeResponse;
import com.farmnexus.model.Initiative;
import com.farmnexus.model.User;
import com.farmnexus.repository.InitiativeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class InitiativeService {

    @Autowired
    private InitiativeRepository initiativeRepository;

    public List<InitiativeResponse> getInitiatives(String currentUserId) {
        return initiativeRepository.findAll().stream()
                .map(initiative -> {
                    InitiativeResponse response = new InitiativeResponse(initiative);
                    response.setJoined(initiative.getParticipantUserIds() != null &&
                                     initiative.getParticipantUserIds().contains(currentUserId));
                    return response;
                })
                .collect(Collectors.toList());
    }

    public InitiativeResponse createInitiative(InitiativeRequest request, User user) {
        Initiative initiative = new Initiative();
        initiative.setId("init-" + UUID.randomUUID());
        initiative.setTitle(request.getTitle().trim());
        initiative.setOwner(request.getOwner() != null ? request.getOwner().trim() : user.getName());
        initiative.setStatus(request.getStatus() != null ? request.getStatus().trim() : "Open");
        initiative.setGoal(request.getGoal().trim());
        initiative.setParticipantUserIds(new ArrayList<>());

        LocalDateTime now = LocalDateTime.now();
        initiative.setCreatedAt(now);
        initiative.setUpdatedAt(now);

        Initiative saved = initiativeRepository.save(initiative);
        return new InitiativeResponse(saved);
    }

    public void joinInitiative(String id, String userId) {
        Initiative initiative = initiativeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Initiative not found"));

        if (initiative.getParticipantUserIds() == null) {
            initiative.setParticipantUserIds(new ArrayList<>());
        }

        if (!initiative.getParticipantUserIds().contains(userId)) {
            initiative.getParticipantUserIds().add(userId);
            initiative.setUpdatedAt(LocalDateTime.now());
            initiativeRepository.save(initiative);
        }
    }

    public void leaveInitiative(String id, String userId) {
        Initiative initiative = initiativeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Initiative not found"));

        if (initiative.getParticipantUserIds() != null) {
            initiative.getParticipantUserIds().remove(userId);
            initiative.setUpdatedAt(LocalDateTime.now());
            initiativeRepository.save(initiative);
        }
    }
}