package dev.eduardo.gerenciador.repository;

import dev.eduardo.gerenciador.domain.Graduacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GraduacaoRepository extends JpaRepository<Graduacao, Long> {
}
