package com.upskillfuture.upskillfuture2030plus.service;

import com.upskillfuture.upskillfuture2030plus.dto.matricula.MatriculaInputDTO;
import com.upskillfuture.upskillfuture2030plus.dto.matricula.MatriculaOutputDTO;
import java.util.List;

public interface MatriculaService {
    MatriculaOutputDTO criar(MatriculaInputDTO dto);
    List<MatriculaOutputDTO> listar();
    MatriculaOutputDTO buscarPorId(Long id);
    MatriculaOutputDTO atualizar(Long id, MatriculaInputDTO dto);
    void remover(Long id);
    List<MatriculaOutputDTO> listarPorUsuario(Long usuarioId);
    List<MatriculaOutputDTO> listarPorTrilha(Long trilhaId);
}
