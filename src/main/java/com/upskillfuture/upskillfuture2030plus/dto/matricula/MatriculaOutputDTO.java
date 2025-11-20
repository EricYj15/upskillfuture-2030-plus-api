package com.upskillfuture.upskillfuture2030plus.dto.matricula;

import com.upskillfuture.upskillfuture2030plus.entity.StatusMatricula;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MatriculaOutputDTO {

    private Long id;
    private Long usuarioId;
    private String usuarioNome;
    private Long trilhaId;
    private String trilhaNome;
    private LocalDate dataInscricao;
    private StatusMatricula status;
}
