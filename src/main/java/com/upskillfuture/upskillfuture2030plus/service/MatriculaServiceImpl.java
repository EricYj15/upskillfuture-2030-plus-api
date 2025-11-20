package com.upskillfuture.upskillfuture2030plus.service;

import com.upskillfuture.upskillfuture2030plus.dto.matricula.MatriculaInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.matricula.MatriculaOutputDTO;
import com.upskillfuture.upskillfuture2030plus.entity.Matricula;
import com.upskillfuture.upskillfuture2030plus.entity.StatusMatricula;
import com.upskillfuture.upskillfuture2030plus.entity.Trilha;
import com.upskillfuture.upskillfuture2030plus.entity.Usuario;
import com.upskillfuture.upskillfuture2030plus.exception.RecursoNaoEncontradoException;
import com.upskillfuture.upskillfuture2030plus.repository.MatriculaRepository;
import com.upskillfuture.upskillfuture2030plus.repository.TrilhaRepository;
import com.upskillfuture.upskillfuture2030plus.repository.UsuarioRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MatriculaServiceImpl implements MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final UsuarioRepository usuarioRepository;
    private final TrilhaRepository trilhaRepository;

    @Override
    public MatriculaOutputDTO criar(MatriculaInputDTO dto) {
        Matricula matricula = matriculaRepository.save(mapToEntity(new Matricula(), dto));
        return mapToDTO(matricula);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatriculaOutputDTO> listar() {
        return matriculaRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public MatriculaOutputDTO buscarPorId(Long id) {
        return mapToDTO(buscarOuFalhar(id));
    }

    @Override
    public MatriculaOutputDTO atualizar(Long id, MatriculaInputDTO dto) {
        Matricula existente = buscarOuFalhar(id);
        Matricula atualizado = matriculaRepository.save(mapToEntity(existente, dto));
        return mapToDTO(atualizado);
    }

    @Override
    public void remover(Long id) {
        Matricula matricula = buscarOuFalhar(id);
        matriculaRepository.delete(matricula);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatriculaOutputDTO> listarPorUsuario(Long usuarioId) {
        return matriculaRepository.findByUsuarioId(usuarioId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatriculaOutputDTO> listarPorTrilha(Long trilhaId) {
        return matriculaRepository.findByTrilhaId(trilhaId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private Matricula buscarOuFalhar(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Matrícula não encontrada para o id " + id));
    }

    private Matricula mapToEntity(Matricula matricula, MatriculaInputDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Usuário não encontrado para o id " + dto.getUsuarioId()));
        Trilha trilha = trilhaRepository.findById(dto.getTrilhaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Trilha não encontrada para o id " + dto.getTrilhaId()));

        matricula.setUsuario(usuario);
        matricula.setTrilha(trilha);
        if (dto.getStatus() != null) {
            matricula.setStatus(dto.getStatus());
        } else if (matricula.getStatus() == null) {
            matricula.setStatus(StatusMatricula.ATIVA);
        }
        return matricula;
    }

    private MatriculaOutputDTO mapToDTO(Matricula matricula) {
        return MatriculaOutputDTO.builder()
                .id(matricula.getId())
                .usuarioId(matricula.getUsuario().getId())
                .usuarioNome(matricula.getUsuario().getNome())
                .trilhaId(matricula.getTrilha().getId())
                .trilhaNome(matricula.getTrilha().getNome())
                .dataInscricao(matricula.getDataInscricao())
                .status(matricula.getStatus())
                .build();
    }
}
