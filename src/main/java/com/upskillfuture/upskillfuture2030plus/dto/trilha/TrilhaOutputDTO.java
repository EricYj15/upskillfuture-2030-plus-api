package com.upskillfuture.upskillfuture2030plus.dto.trilha;

import com.upskillfuture.upskillfuture2030plus.entity.NivelTrilha;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TrilhaOutputDTO {

    private Long id;
    private String nome;
    private String descricao;
    private NivelTrilha nivel;
    private Integer cargaHoraria;
    private String focoPrincipal;
    private Boolean ativo;
}
