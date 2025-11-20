package com.upskillfuture.upskillfuture2030plus.service;

import com.upskillfuture.upskillfuture2030plus.dto.trilha.TrilhaInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.trilha.TrilhaOutputDTO;
import java.util.List;

public interface TrilhaService {
    TrilhaOutputDTO criar(TrilhaInputDTO dto);
    List<TrilhaOutputDTO> listar();
    TrilhaOutputDTO buscarPorId(Long id);
    TrilhaOutputDTO atualizar(Long id, TrilhaInputDTO dto);
    void remover(Long id);
    List<TrilhaOutputDTO> buscarPorFoco(String foco);
}
