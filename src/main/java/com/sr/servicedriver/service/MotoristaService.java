package com.sr.servicedriver.service;

import com.sr.servicedriver.dto.*;
import com.sr.servicedriver.model.Motorista;
import com.sr.servicedriver.repository.MotoristaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MotoristaService {
    private final MotoristaRepository repository;

    @Transactional
    public MotoristaResponseDTO criar(CriarMotoristaDTO dto) {
        if (repository.existsByCnh(dto.cnh())) {
            throw new IllegalArgumentException("CNH já cadastrada.");
        }
        var motorista = Motorista.builder()
                .nome(dto.nome())
                .cnh(dto.cnh())
                .build();
        return MotoristaResponseDTO.fromEntity(repository.save(motorista));
    }

    @Transactional(readOnly = true)
    public MotoristaResponseDTO buscar(UUID id) {
        return repository.findById(id)
                .map(MotoristaResponseDTO::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException("Motorista não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<MotoristaResponseDTO> listar() {
        return repository.findAll().stream()
                .map(MotoristaResponseDTO::fromEntity)
                .toList();
    }
}