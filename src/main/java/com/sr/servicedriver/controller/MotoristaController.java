package com.sr.servicedriver.controller;

import com.sr.servicedriver.dto.*;
import com.sr.servicedriver.service.MotoristaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/motoristas")
@RequiredArgsConstructor
public class MotoristaController {
    private final MotoristaService service;

    @PostMapping
    public ResponseEntity<MotoristaResponseDTO> criar(@Valid @RequestBody CriarMotoristaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @GetMapping
    public ResponseEntity<List<MotoristaResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MotoristaResponseDTO> buscar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscar(id));
    }
}