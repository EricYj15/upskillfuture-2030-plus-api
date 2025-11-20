package com.upskillfuture.upskillfuture2030plus.dto.matricula;

import com.upskillfuture.upskillfuture2030plus.entity.StatusMatricula;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MatriculaInputDTO {

    @NotNull
    private Long usuarioId;

    @NotNull
    private Long trilhaId;

    private StatusMatricula status;
}
