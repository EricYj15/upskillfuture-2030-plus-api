package com.upskillfuture.upskillfuture2030plus.service;

import com.upskillfuture.upskillfuture2030plus.dto.trilha.TrilhaInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.trilha.TrilhaOutputDTO;
import com.upskillfuture.upskillfuture2030plus.entity.Trilha;
import com.upskillfuture.upskillfuture2030plus.exception.RecursoNaoEncontradoException;
import com.upskillfuture.upskillfuture2030plus.repository.TrilhaRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TrilhaServiceImpl implements TrilhaService {

    private final TrilhaRepository trilhaRepository;

    @Override
    public TrilhaOutputDTO criar(TrilhaInputDTO dto) {
        Trilha trilha = trilhaRepository.save(mapToEntity(new Trilha(), dto));
        return mapToDTO(trilha);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrilhaOutputDTO> listar() {
        return trilhaRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TrilhaOutputDTO buscarPorId(Long id) {
        return mapToDTO(buscarOuFalhar(id));
    }

    @Override
    public TrilhaOutputDTO atualizar(Long id, TrilhaInputDTO dto) {
        Trilha existente = buscarOuFalhar(id);
        Trilha atualizado = trilhaRepository.save(mapToEntity(existente, dto));
        return mapToDTO(atualizado);
    }

    @Override
    public void remover(Long id) {
        Trilha trilha = buscarOuFalhar(id);
        trilhaRepository.delete(trilha);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrilhaOutputDTO> buscarPorFoco(String foco) {
        return trilhaRepository.findByFocoPrincipalIgnoreCase(foco).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private Trilha buscarOuFalhar(Long id) {
        return trilhaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Trilha não encontrada para o id " + id));
    }

    private Trilha mapToEntity(Trilha entidade, TrilhaInputDTO dto) {
        entidade.setNome(dto.getNome());
        entidade.setDescricao(dto.getDescricao());
        entidade.setNivel(dto.getNivel());
        entidade.setCargaHoraria(dto.getCargaHoraria());
        entidade.setFocoPrincipal(dto.getFocoPrincipal());
        entidade.setAtivo(dto.getAtivo() != null ? dto.getAtivo() : Boolean.TRUE);
        return entidade;
    }

    private TrilhaOutputDTO mapToDTO(Trilha entidade) {
        return TrilhaOutputDTO.builder()
                .id(entidade.getId())
                .nome(entidade.getNome())
                .descricao(entidade.getDescricao())
                .nivel(entidade.getNivel())
                .cargaHoraria(entidade.getCargaHoraria())
                .focoPrincipal(entidade.getFocoPrincipal())
                .ativo(entidade.getAtivo())
                .build();
    }
}
