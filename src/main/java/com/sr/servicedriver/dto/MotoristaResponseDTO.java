package com.sr.servicedriver.dto;
import com.sr.servicedriver.model.Motorista;
import java.util.UUID;

public record MotoristaResponseDTO(UUID id, String nome, String cnh) {
    public static MotoristaResponseDTO fromEntity(Motorista m) {
        return new MotoristaResponseDTO(m.getId(), m.getNome(), m.getCnh());
    }
}