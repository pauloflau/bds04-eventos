package com.devsuperior.bds04.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.services.EventService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService service;

    @GetMapping
    public ResponseEntity<Page<EventDTO>> findAll(Pageable pageable) {
        Page<EventDTO> list = service.findAllPaged(pageable);
        return ResponseEntity.ok(list);
    }
    
    @PreAuthorize("hasAnyRole('CLIENT','ADMIN')")
    @PostMapping()
    public ResponseEntity<EventDTO> inserir(@Valid @RequestBody EventDTO dto) {
        dto = service.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }
    
    @PreAuthorize("hasAnyRole('CLIENT','ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<EventDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody EventDTO dto) {

        dto = service.atualizar(id, dto);
        return ResponseEntity.ok(dto);
    }
}