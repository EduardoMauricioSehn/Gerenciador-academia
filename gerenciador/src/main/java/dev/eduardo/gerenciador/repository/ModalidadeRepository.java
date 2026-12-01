package dev.eduardo.gerenciador.repository;

import dev.eduardo.gerenciador.domain.Modalidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModalidadeRepository extends JpaRepository<Modalidade, Long> {
}
