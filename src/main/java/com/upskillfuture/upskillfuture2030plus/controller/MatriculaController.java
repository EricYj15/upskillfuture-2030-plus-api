package com.upskillfuture.upskillfuture2030plus.controller;

import com.upskillfuture.upskillfuture2030plus.dto.matricula.MatriculaInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.matricula.MatriculaOutputDTO;
import com.upskillfuture.upskillfuture2030plus.service.MatriculaService;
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
@RequestMapping("/matriculas")
@RequiredArgsConstructor
public class MatriculaController {

    private final MatriculaService matriculaService;

    @PostMapping
    public ResponseEntity<MatriculaOutputDTO> criar(@Valid @RequestBody MatriculaInputDTO dto) {
        MatriculaOutputDTO created = matriculaService.criar(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public ResponseEntity<List<MatriculaOutputDTO>> listar() {
        return ResponseEntity.ok(matriculaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatriculaOutputDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(matriculaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatriculaOutputDTO> atualizar(@PathVariable Long id,
                                                        @Valid @RequestBody MatriculaInputDTO dto) {
        return ResponseEntity.ok(matriculaService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        matriculaService.remover(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<MatriculaOutputDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(matriculaService.listarPorUsuario(usuarioId));
    }

    @GetMapping("/trilha/{trilhaId}")
    public ResponseEntity<List<MatriculaOutputDTO>> listarPorTrilha(@PathVariable Long trilhaId) {
        return ResponseEntity.ok(matriculaService.listarPorTrilha(trilhaId));
    }
}
