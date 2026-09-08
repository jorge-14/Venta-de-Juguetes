package com.jorge.georgej14.application.usecase;

import com.jorge.georgej14.application.port.input.PageListUserUseCase;
import com.jorge.georgej14.application.port.output.UserRepositoryPort;
import com.jorge.georgej14.domain.model.UserModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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

@Service
public class PageListUserUseCaseImpl implements PageListUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public PageListUserUseCaseImpl(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public Page<UserModel> findAllPaginated(Pageable pageable) {
        Page<UserModel> pageList = userRepositoryPort.getListPageUser(pageable);
        return pageList;
    }
}
