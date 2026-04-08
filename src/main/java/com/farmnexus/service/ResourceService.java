package com.farmnexus.service;

import com.farmnexus.dto.ResourceRequest;
import com.farmnexus.dto.ResourceResponse;
import com.farmnexus.model.Resource;
import com.farmnexus.model.User;
import com.farmnexus.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ResourceService {

    @Autowired
    private ResourceRepository resourceRepository;

    public List<ResourceResponse> getResources(String search, String userRole) {
        List<Resource> resources = resourceRepository.findAll();

        return resources.stream()
                .filter(resource -> {
                    // Check if user role is allowed
                    boolean roleAllowed = "admin".equals(userRole) ||
                            (resource.getAudience() != null && resource.getAudience().contains(userRole));
                    if (!roleAllowed) return false;

                    // Apply search filter
                    if (search == null || search.trim().isEmpty()) return true;

                    String searchLower = search.toLowerCase();
                    return resource.getTitle().toLowerCase().contains(searchLower) ||
                           resource.getType().toLowerCase().contains(searchLower) ||
                           resource.getProvider().toLowerCase().contains(searchLower) ||
                           resource.getContent().toLowerCase().contains(searchLower);
                })
                .map(ResourceResponse::new)
                .collect(Collectors.toList());
    }

    public ResourceResponse createResource(ResourceRequest request, User user) {
        Resource resource = new Resource();
        resource.setId("res-" + UUID.randomUUID());
        resource.setTitle(request.getTitle().trim());
        resource.setType(request.getType().trim());
        resource.setProvider(request.getProvider() != null ? request.getProvider().trim() : user.getName());
        resource.setContent(request.getContent().trim());
        resource.setAudience(request.getAudience());
        resource.setCreatedByUserId(user.getId());
        resource.setCreatedByRole(user.getRole().name().toLowerCase());

        LocalDateTime now = LocalDateTime.now();
        resource.setCreatedAt(now);
        resource.setUpdatedAt(now);

        Resource saved = resourceRepository.save(resource);
        return new ResourceResponse(saved);
    }

    public ResourceResponse updateResource(String id, ResourceRequest request, User user) {
        Resource resource = resourceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Resource not found"));

        // Check permissions
        boolean isOwner = resource.getCreatedByUserId().equals(user.getId());
        boolean isAdmin = "admin".equals(user.getRole().name().toLowerCase());
        if (!isAdmin && !isOwner) {
            throw new IllegalArgumentException("You can edit only your own resources");
        }

        if (request.getTitle() != null) resource.setTitle(request.getTitle().trim());
        if (request.getType() != null) resource.setType(request.getType().trim());
        if (request.getProvider() != null) resource.setProvider(request.getProvider().trim());
        if (request.getContent() != null) resource.setContent(request.getContent().trim());
        if (request.getAudience() != null) {
            if (request.getAudience().isEmpty()) {
                throw new IllegalArgumentException("Audience must include at least one valid role");
            }
            resource.setAudience(request.getAudience());
        }

        // Validate required fields
        if (resource.getTitle().isEmpty() || resource.getType().isEmpty() ||
            resource.getProvider().isEmpty() || resource.getContent().isEmpty()) {
            throw new IllegalArgumentException("Title, type, provider, and content cannot be empty");
        }

        resource.setUpdatedAt(LocalDateTime.now());

        Resource saved = resourceRepository.save(resource);
        return new ResourceResponse(saved);
    }

    public void deleteResource(String id, User user) {
        Resource resource = resourceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Resource not found"));

        // Only admins can delete
        if (!"admin".equals(user.getRole().name().toLowerCase())) {
            throw new IllegalArgumentException("Insufficient permissions");
        }

        resourceRepository.delete(resource);
    }
}