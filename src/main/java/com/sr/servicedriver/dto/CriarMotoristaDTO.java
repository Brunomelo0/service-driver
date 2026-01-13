package com.sr.servicedriver.dto;
import jakarta.validation.constraints.NotBlank;

public record CriarMotoristaDTO(
    @NotBlank String nome, 
    @NotBlank String cnh
) {}