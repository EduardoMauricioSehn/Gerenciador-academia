package dev.eduardo.gerenciador.repository;

import dev.eduardo.gerenciador.domain.FaturaMatricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FaturaMatriculaRepository extends JpaRepository<FaturaMatricula, Long> {
}
