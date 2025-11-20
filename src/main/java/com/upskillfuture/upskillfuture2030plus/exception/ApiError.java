package com.upskillfuture.upskillfuture2030plus.exception;

import java.time.OffsetDateTime;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@Builder
public class ApiError {

    private OffsetDateTime timestamp;
    private int status;
    private String erro;
    private String mensagem;
    private List<ErroCampo> campos;

    public static ApiError from(HttpStatus status, String mensagem, List<ErroCampo> campos) {
        return ApiError.builder()
                .timestamp(OffsetDateTime.now())
                .status(status.value())
                .erro(status.getReasonPhrase())
                .mensagem(mensagem)
                .campos(campos)
                .build();
    }
}
