package com.upskillfuture.upskillfuture2030plus.dto.usuario;

import com.upskillfuture.upskillfuture2030plus.entity.NivelCarreira;
import com.upskillfuture.upskillfuture2030plus.entity.RiscoAutomacao;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UsuarioOutputDTO {

    private Long id;
    private String nome;
    private String email;
    private String areaAtuacao;
    private NivelCarreira nivelCarreira;
    private RiscoAutomacao riscoAutomacao;
    private LocalDate dataCadastro;
}
