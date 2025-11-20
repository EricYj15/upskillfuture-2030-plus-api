package com.upskillfuture.upskillfuture2030plus.dto.trilha;

import com.upskillfuture.upskillfuture2030plus.entity.NivelTrilha;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrilhaInputDTO {

    @NotBlank
    @Size(min = 5, max = 150)
    private String nome;

    @Size(max = 500)
    private String descricao;

    @NotNull
    private NivelTrilha nivel;

    @NotNull
    @Min(1)
    private Integer cargaHoraria;

    @NotBlank
    private String focoPrincipal;

    private Boolean ativo = Boolean.TRUE;
}
