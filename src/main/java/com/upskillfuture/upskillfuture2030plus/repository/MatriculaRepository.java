package com.upskillfuture.upskillfuture2030plus.repository;

import com.upskillfuture.upskillfuture2030plus.entity.Matricula;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByUsuarioId(Long usuarioId);
    List<Matricula> findByTrilhaId(Long trilhaId);
}
