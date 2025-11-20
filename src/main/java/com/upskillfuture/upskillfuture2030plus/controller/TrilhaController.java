package com.upskillfuture.upskillfuture2030plus.controller;

import com.upskillfuture.upskillfuture2030plus.dto.trilha.TrilhaInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.trilha.TrilhaOutputDTO;
import com.upskillfuture.upskillfuture2030plus.service.TrilhaService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/trilhas")
@RequiredArgsConstructor
public class TrilhaController {

    private final TrilhaService trilhaService;

    @PostMapping
    public ResponseEntity<TrilhaOutputDTO> criar(@Valid @RequestBody TrilhaInputDTO dto) {
        TrilhaOutputDTO created = trilhaService.criar(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public ResponseEntity<List<TrilhaOutputDTO>> listar() {
        return ResponseEntity.ok(trilhaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrilhaOutputDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(trilhaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrilhaOutputDTO> atualizar(@PathVariable Long id,
                                                     @Valid @RequestBody TrilhaInputDTO dto) {
        return ResponseEntity.ok(trilhaService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        trilhaService.remover(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/foco/{foco}")
    public ResponseEntity<List<TrilhaOutputDTO>> buscarPorFoco(@PathVariable String foco) {
        return ResponseEntity.ok(trilhaService.buscarPorFoco(foco));
    }
}
