package com.upskillfuture.upskillfuture2030plus.service;

import com.upskillfuture.upskillfuture2030plus.dto.usuario.UsuarioInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.usuario.UsuarioOutputDTO;
import com.upskillfuture.upskillfuture2030plus.entity.Usuario;
import com.upskillfuture.upskillfuture2030plus.exception.RegraNegocioException;
import com.upskillfuture.upskillfuture2030plus.exception.RecursoNaoEncontradoException;
import com.upskillfuture.upskillfuture2030plus.repository.UsuarioRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UsuarioOutputDTO criar(UsuarioInputDTO dto) {
        validarEmailEmUso(dto.getEmail(), null);
        Usuario usuario = usuarioRepository.save(mapToEntity(new Usuario(), dto));
        return mapToDTO(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioOutputDTO> listar() {
        return usuarioRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioOutputDTO buscarPorId(Long id) {
        Usuario usuario = buscarOuFalhar(id);
        return mapToDTO(usuario);
    }

    @Override
    public UsuarioOutputDTO atualizar(Long id, UsuarioInputDTO dto) {
        Usuario usuario = buscarOuFalhar(id);
        validarEmailEmUso(dto.getEmail(), id);
        Usuario atualizado = usuarioRepository.save(mapToEntity(usuario, dto));
        return mapToDTO(atualizado);
    }

    @Override
    public void remover(Long id) {
        Usuario usuario = buscarOuFalhar(id);
        usuarioRepository.delete(usuario);
    }

    private Usuario buscarOuFalhar(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado para o id " + id));
    }

    private void validarEmailEmUso(String email, Long idAtual) {
        usuarioRepository.findByEmailIgnoreCase(email)
                .ifPresent(usuario -> {
                    if (idAtual == null || !usuario.getId().equals(idAtual)) {
                        throw new RegraNegocioException("E-mail já cadastrado");
                    }
                });
    }

    private Usuario mapToEntity(Usuario usuario, UsuarioInputDTO dto) {
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setAreaAtuacao(dto.getAreaAtuacao());
        usuario.setNivelCarreira(dto.getNivelCarreira());
        usuario.setRiscoAutomacao(dto.getRiscoAutomacao());
        return usuario;
    }

    private UsuarioOutputDTO mapToDTO(Usuario usuario) {
        return UsuarioOutputDTO.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .areaAtuacao(usuario.getAreaAtuacao())
                .nivelCarreira(usuario.getNivelCarreira())
                .riscoAutomacao(usuario.getRiscoAutomacao())
                .dataCadastro(usuario.getDataCadastro())
                .build();
    }
}
