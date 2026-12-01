package dev.eduardo.gerenciador.repository;


import dev.eduardo.gerenciador.domain.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
}
