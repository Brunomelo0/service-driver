package com.sr.servicedriver.repository;

import com.sr.servicedriver.model.Motorista;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface MotoristaRepository extends JpaRepository<Motorista, UUID> {
    boolean existsByCnh(String cnh);
}