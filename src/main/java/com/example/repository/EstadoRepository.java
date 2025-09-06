package com.example.repository;

import com.example.domain.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstadoRepository extends JpaRepository<Estado, Long> {
    Optional<Estado> findByAmbitoAndNombreEstado(String ambito, String nombreEstado);
}
