package com.farmnexus.service;

import com.farmnexus.dto.SectorRequest;
import com.farmnexus.dto.SectorResponse;
import com.farmnexus.model.Sector;
import com.farmnexus.repository.SectorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SectorService {

    @Autowired
    private SectorRepository sectorRepository;

    public List<SectorResponse> getAllSectors() {
        return sectorRepository.findAll().stream()
                .map(SectorResponse::new)
                .collect(Collectors.toList());
    }

    public SectorResponse createSector(SectorRequest request) {
        Sector sector = new Sector();
        sector.setId("sec-" + UUID.randomUUID());
        sector.setSector(request.getSector().trim());
        sector.setOpportunity(request.getOpportunity().trim());
        sector.setImpact(request.getImpact().trim());
        sector.setCreatedAt(LocalDateTime.now());

        Sector saved = sectorRepository.save(sector);
        return new SectorResponse(saved);
    }
}