package com.upskillfuture.upskillfuture2030plus.service;

import com.upskillfuture.upskillfuture2030plus.dto.usuario.UsuarioInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.usuario.UsuarioOutputDTO;
import java.util.List;

public interface UsuarioService {
    UsuarioOutputDTO criar(UsuarioInputDTO dto);
    List<UsuarioOutputDTO> listar();
    UsuarioOutputDTO buscarPorId(Long id);
    UsuarioOutputDTO atualizar(Long id, UsuarioInputDTO dto);
    void remover(Long id);
}
