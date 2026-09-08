package com.jorge.georgej14.infrastructure.adapter.input.rest.dto;

import lombok.*;

/*
 *----------------------------------------
 *   Código de Aplicación:
 *   Código de Objeto:
 *   Descripción:
 *   Author Prog: Jorge Luis Choque Callizaya
 *----------------------------------------
 *   Fecha | Autor | Comentario
 *   08.09.2026 | Jorge Luis Choque Callizaya | Creación Inicial
 *----------------------------------------
 */
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseBody<T> {

    private String code = "000";
    private String message;
    private T data;

    public static <T> ResponseBody<T> success(T data) {
        return ResponseBody.<T>builder()
                .code("000")
                .message("Operación exitosa")
                .data(data)
                .build();
    }

    public static <T> ResponseBody<T> success(String message, T data) {
        return ResponseBody.<T>builder()
                .code("000")
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ResponseBody<T> error(String code, String message) {
        return ResponseBody.<T>builder()
                .code(code)
                .message(message)
                .build();
    }

    public static <T> ResponseBody<T> error(String code, String message, T data) {
        return ResponseBody.<T>builder()
                .code(code)
                .message(message)
                .data(data)
                .build();
    }
}
