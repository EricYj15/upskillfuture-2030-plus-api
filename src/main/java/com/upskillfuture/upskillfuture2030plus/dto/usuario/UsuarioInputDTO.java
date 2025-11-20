package com.upskillfuture.upskillfuture2030plus.dto.usuario;

import com.upskillfuture.upskillfuture2030plus.entity.NivelCarreira;
import com.upskillfuture.upskillfuture2030plus.entity.RiscoAutomacao;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioInputDTO {

    @NotBlank
    @Size(min = 3, max = 100)
    private String nome;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String areaAtuacao;

    @NotNull
    private NivelCarreira nivelCarreira;

    @NotNull
    private RiscoAutomacao riscoAutomacao;
}
