package com.jorge.georgej14.infrastructure.adapter.input.rest.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/*
 *----------------------------------------
 *   Código de Aplicación:
 *   Código de Objeto:
 *   Descripción:
 *   Author Prog: Jorge Luis Choque Callizaya
 *----------------------------------------
 *   Fecha | Autor | Comentario
 *   04.09.2026 | Jorge Luis Choque Callizaya | Creación Inicial
 *----------------------------------------
 */

@Getter
@Setter
@Builder
public class UserPageResponseDto {

    private List<UserResponseDto> content;
    private int currentPage;
    private int pageSize;
    private long totalElements;
    private int totalPages;
}
