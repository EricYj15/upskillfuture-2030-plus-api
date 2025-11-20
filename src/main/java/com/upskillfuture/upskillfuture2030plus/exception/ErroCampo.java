package com.upskillfuture.upskillfuture2030plus.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErroCampo {
    private String campo;
    private String mensagem;
}
