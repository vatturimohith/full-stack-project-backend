package com.farmnexus.config;

import com.farmnexus.model.*;
import com.farmnexus.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeData(@Autowired UserRepository userRepository,
                                           @Autowired ResourceRepository resourceRepository,
                                           @Autowired SectorRepository sectorRepository,
                                           @Autowired InitiativeRepository initiativeRepository,
                                           @Autowired DiscussionRepository discussionRepository,
                                           @Autowired PasswordEncoder passwordEncoder) {
        return args -> {
            LocalDateTime now = LocalDateTime.now();

            // Initialize users if not exist
            if (userRepository.count() == 0) {
                createDefaultUsers(userRepository, passwordEncoder, now);
            }

            // Initialize resources if not exist
            if (resourceRepository.count() == 0) {
                createDefaultResources(resourceRepository, now);
            }

            // Initialize sectors if not exist
            if (sectorRepository.count() == 0) {
                createDefaultSectors(sectorRepository, now);
            }

            // Initialize initiatives if not exist
            if (initiativeRepository.count() == 0) {
                createDefaultInitiatives(initiativeRepository, now);
            }

            // Initialize discussions if not exist
            if (discussionRepository.count() == 0) {
                createDefaultDiscussions(discussionRepository, now);
            }

            System.out.println("✓ Database initialized successfully");
        };
    }

    private void createDefaultUsers(UserRepository userRepository, PasswordEncoder passwordEncoder, LocalDateTime now) {
        User admin = new User();
        admin.setId("u-" + UUID.randomUUID());
        admin.setName("Platform Admin");
        admin.setUsername("admin");
        admin.setPasswordHash(passwordEncoder.encode("admin123"));
        admin.setRole(UserRole.ADMIN);
        admin.setCreatedAt(now);
        admin.setEnabled(true);
        userRepository.save(admin);

        User farmer = new User();
        farmer.setId("u-" + UUID.randomUUID());
        farmer.setName("Farmer Demo");
        farmer.setUsername("farmer");
        farmer.setPasswordHash(passwordEncoder.encode("farmer123"));
        farmer.setRole(UserRole.FARMER);
        farmer.setCreatedAt(now);
        farmer.setEnabled(true);
        userRepository.save(farmer);

        User expert = new User();
        expert.setId("u-" + UUID.randomUUID());
        expert.setName("Expert Demo");
        expert.setUsername("expert");
        expert.setPasswordHash(passwordEncoder.encode("expert123"));
        expert.setRole(UserRole.EXPERT);
        expert.setCreatedAt(now);
        expert.setEnabled(true);
        userRepository.save(expert);

        User publicUser = new User();
        publicUser.setId("u-" + UUID.randomUUID());
        publicUser.setName("Public Demo");
        publicUser.setUsername("public");
        publicUser.setPasswordHash(passwordEncoder.encode("public123"));
        publicUser.setRole(UserRole.PUBLIC);
        publicUser.setCreatedAt(now);
        publicUser.setEnabled(true);
        userRepository.save(publicUser);
    }

    private void createDefaultResources(ResourceRepository resourceRepository, LocalDateTime now) {
        List<Resource> resources = Arrays.asList(
            createResource("res-" + UUID.randomUUID(), "Soil Health and Fertility Basics", "Guide",
                Arrays.asList("farmer", "expert"), "Agri University Cell",
                "Step-by-step practices for maintaining soil health and improving yields.", now),
            createResource("res-" + UUID.randomUUID(), "PM-KISAN and Subsidy Checklist", "Scheme",
                Arrays.asList("farmer", "admin"), "Government Support Desk",
                "Eligibility criteria and application checklist for major farmer schemes.", now),
            createResource("res-" + UUID.randomUUID(), "Community Awareness Toolkit", "Campaign",
                Arrays.asList("public", "admin"), "Rural Outreach Team",
                "Material to conduct social campaigns around farming awareness.", now),
            createResource("res-" + UUID.randomUUID(), "Pest Outbreak Rapid Response Note", "Advisory",
                Arrays.asList("expert", "farmer"), "Plant Protection Unit",
                "Quick decision tree to assess pest outbreaks and immediate control actions.", now)
        );

        resourceRepository.saveAll(resources);
    }

    private Resource createResource(String id, String title, String type, List<String> audience,
                                  String provider, String content, LocalDateTime now) {
        Resource resource = new Resource();
        resource.setId(id);
        resource.setTitle(title);
        resource.setType(type);
        resource.setAudience(audience);
        resource.setProvider(provider);
        resource.setContent(content);
        resource.setCreatedByUserId(null);
        resource.setCreatedByRole("system");
        resource.setCreatedAt(now);
        resource.setUpdatedAt(now);
        return resource;
    }

    private void createDefaultSectors(SectorRepository sectorRepository, LocalDateTime now) {
        List<Sector> sectors = Arrays.asList(
            createSector("sec-" + UUID.randomUUID(), "Agri-Finance", "Low-interest crop loan clinic",
                "Improves seasonal working capital for small farmers.", now),
            createSector("sec-" + UUID.randomUUID(), "Food Processing", "Contract supply for tomato and millet clusters",
                "Reduces post-harvest losses and improves price stability.", now),
            createSector("sec-" + UUID.randomUUID(), "Retail & E-commerce", "Direct farm-to-home produce partnerships",
                "Boosts farmer income and consumer traceability.", now),
            createSector("sec-" + UUID.randomUUID(), "Technology", "IoT irrigation and weather-alert pilot",
                "Supports better water use and crop planning.", now)
        );

        sectorRepository.saveAll(sectors);
    }

    private Sector createSector(String id, String sector, String opportunity, String impact, LocalDateTime now) {
        Sector sec = new Sector();
        sec.setId(id);
        sec.setSector(sector);
        sec.setOpportunity(opportunity);
        sec.setImpact(impact);
        sec.setCreatedAt(now);
        return sec;
    }

    private void createDefaultInitiatives(InitiativeRepository initiativeRepository, LocalDateTime now) {
        List<Initiative> initiatives = Arrays.asList(
            createInitiative("init-" + UUID.randomUUID(), "Village Soil Health Week", "Agricultural Expert Network",
                "Open", "Screen 2,000 farms and issue corrective plans.", now),
            createInitiative("init-" + UUID.randomUUID(), "Farm-to-School Nutrition Drive", "Public + Local NGOs",
                "Open", "Connect local produce to school meal programs.", now),
            createInitiative("init-" + UUID.randomUUID(), "Market Linkage Sprint", "Admin + Sector Partners",
                "Planning", "Create direct buyer channels before harvest season.", now)
        );

        initiativeRepository.saveAll(initiatives);
    }

    private Initiative createInitiative(String id, String title, String owner, String status, String goal, LocalDateTime now) {
        Initiative initiative = new Initiative();
        initiative.setId(id);
        initiative.setTitle(title);
        initiative.setOwner(owner);
        initiative.setStatus(status);
        initiative.setGoal(goal);
        initiative.setParticipantUserIds(new ArrayList<>());
        initiative.setCreatedAt(now);
        initiative.setUpdatedAt(now);
        return initiative;
    }

    private void createDefaultDiscussions(DiscussionRepository discussionRepository, LocalDateTime now) {
        List<Discussion> discussions = Arrays.asList(
            createDiscussion("disc-" + UUID.randomUUID(), null, "Farmer Group - Kurnool", "farmer",
                "Looking for low-cost drip irrigation options for groundnut fields.", now),
            createDiscussion("disc-" + UUID.randomUUID(), null, "Dr. Meera (Agri Expert)", "expert",
                "I can host a short session this Friday on pest management for pulses.", now),
            createDiscussion("disc-" + UUID.randomUUID(), null, "Community Volunteer Team", "public",
                "We can support weekend awareness stalls in urban markets.", now)
        );

        discussionRepository.saveAll(discussions);
    }

    private Discussion createDiscussion(String id, String authorId, String authorName, String role, String text, LocalDateTime now) {
        Discussion discussion = new Discussion();
        discussion.setId(id);
        discussion.setAuthorId(authorId);
        discussion.setAuthorName(authorName);
        discussion.setRole(role);
        discussion.setText(text);
        discussion.setCreatedAt(now);
        return discussion;
    }
}
