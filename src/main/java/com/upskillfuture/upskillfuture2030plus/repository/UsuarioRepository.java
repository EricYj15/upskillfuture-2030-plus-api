package com.upskillfuture.upskillfuture2030plus.repository;

import com.upskillfuture.upskillfuture2030plus.entity.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmailIgnoreCase(String email);
}
