package com.upskillfuture.upskillfuture2030plus.repository;

import com.upskillfuture.upskillfuture2030plus.entity.Trilha;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrilhaRepository extends JpaRepository<Trilha, Long> {
    List<Trilha> findByFocoPrincipalIgnoreCase(String focoPrincipal);
}
