package com.farmnexus.controller;

import com.farmnexus.dto.ErrorResponse;
import com.farmnexus.dto.SectorRequest;
import com.farmnexus.dto.SectorResponse;
import com.farmnexus.service.SectorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sectors")
public class SectorController {

    @Autowired
    private SectorService sectorService;

    @GetMapping
    public ResponseEntity<List<SectorResponse>> getSectors() {
        List<SectorResponse> sectors = sectorService.getAllSectors();
        return ResponseEntity.ok(sectors);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createSector(@Valid @RequestBody SectorRequest request) {
        try {
            SectorResponse response = sectorService.createSector(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
}