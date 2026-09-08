package com.jorge.georgej14.application.usecase;

import com.jorge.georgej14.application.port.input.CrudUserUseCase;
import com.jorge.georgej14.domain.exception.BusinessApiException;
import com.jorge.georgej14.domain.exception.TechnicalApiException;
import com.jorge.georgej14.domain.exception.UserNotFoundException;
import com.jorge.georgej14.domain.model.UserModel;
import com.jorge.georgej14.application.port.output.UserRepositoryPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/*
 *----------------------------------------
 *   Código de Aplicación:
 *   Código de Objeto:
 *   Descripción:
 *   Author Prog: Jorge Luis Choque Callizaya
 *----------------------------------------
 *   Fecha | Autor | Comentario
 *   03.09.2026 | Jorge Luis Choque Callizaya | Creación Inicial
 *----------------------------------------
 */

@Service
@Slf4j
public class CrudUserUseCaseImpl implements CrudUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public CrudUserUseCaseImpl(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    @Transactional
    public UserModel createUser(UserModel userModel) {
        if (userModel.getName() == null || userModel.getName().trim().isEmpty()) {
            log.error("Error de validación: el nombre es requerido");
            throw new BusinessApiException(HttpStatus.BAD_REQUEST, "El nombre del usuario es requerido");
        }

        UserModel savedUser = userRepositoryPort.saveUser(userModel);
        if (savedUser == null || savedUser.getId() == null) {
            log.error("Error crítico: el usuario guardado: {}", userModel.getEmail());
            throw new TechnicalApiException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al guardar el usuario: no se generó ID");
        }
        return savedUser;
    }

    @Override
    @Transactional
    public UserModel updateUser(Long id, UserModel user) {
        if (id == null) {
            log.error("Error de validación: el id es requerido");
            throw new BusinessApiException(HttpStatus.BAD_REQUEST, "El id del usuario es requerido");
        }

        UserModel userModel = userRepositoryPort.getUserById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (user.getName() == null || userModel.getName().trim().isEmpty()) {
            log.error("Error de validación: el nombre es requerido");
            throw new BusinessApiException(HttpStatus.BAD_REQUEST, "El nombre del usuario es requerido");
        }

        userModel.setName(user.getName());
        userModel.setEmail(user.getEmail());

        UserModel savedUser = userRepositoryPort.saveUser(userModel);
        if (savedUser == null || savedUser.getId() == null) {
            log.error("Error crítico: el usuario guardado es null para email: {}", userModel.getEmail());
            throw new TechnicalApiException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al guardar el usuario: no se generó ID");
        }
        return savedUser;
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (id == null) {
            log.error("Error de validación: el id es requerido");
            throw new BusinessApiException(HttpStatus.BAD_REQUEST, "El id del usuario es requerido");
        }
        userRepositoryPort.deleteUserById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserModel> listAll() {
        List<UserModel> users = userRepositoryPort.listAllUser();
        if (users.isEmpty()) {
            log.info("No se encontraron usuarios registrados");
        } else {
            log.info("Encontrados {} usuarios", users.size());
        }
        return users;
    }
}
