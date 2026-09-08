package com.jorge.georgej14.infrastructure.adapter.input.rest;

import com.jorge.georgej14.application.port.input.CrudUserUseCase;
import com.jorge.georgej14.application.port.input.PageListUserUseCase;
import com.jorge.georgej14.infrastructure.adapter.input.rest.dto.ResponseBody;
import com.jorge.georgej14.domain.model.UserModel;
import com.jorge.georgej14.infrastructure.adapter.input.rest.mapper.UserRestMapper;
import com.jorge.georgej14.infrastructure.adapter.input.rest.request.UpdateUserRequestDto;
import com.jorge.georgej14.infrastructure.adapter.input.rest.request.UserRequestDto;
import com.jorge.georgej14.infrastructure.adapter.input.rest.response.UserPageResponseDto;
import com.jorge.georgej14.infrastructure.adapter.input.rest.response.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final CrudUserUseCase crudUserUseCase;
    private final PageListUserUseCase pageListUserUseCase;
    private final UserRestMapper mapper;

    public UserController(CrudUserUseCase crudUserUseCase, UserRestMapper mapper, PageListUserUseCase pageListUserUseCase) {
        this.crudUserUseCase = crudUserUseCase;
        this.mapper = mapper;
        this.pageListUserUseCase = pageListUserUseCase;
    }

    @PostMapping("/create-user")
    public ResponseEntity<ResponseBody<UserResponseDto>> create(@RequestBody UserRequestDto request) {
        UserModel model = mapper.toModel(request);
        UserModel created = crudUserUseCase.createUser(model);
        UserResponseDto response = mapper.toResponse(created);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseBody.success("Usuario creado exitosamente", response));
    }

    @GetMapping("/list-user")
    public ResponseEntity<ResponseBody<List<UserResponseDto>>> listUser() {
        List<UserResponseDto> response = crudUserUseCase.listAll().stream()
                .map(mapper::toResponse)
                .toList();
        return ResponseEntity.ok(ResponseBody.success("Usuarios listados exitosamente", response));
    }

    @PutMapping("/update-user/{id}")
    public ResponseEntity<ResponseBody<UserResponseDto>> update(@PathVariable Long id,
                                                                @RequestBody UpdateUserRequestDto request) {
        UserModel model = mapper.toModel(request);
        UserModel updated = crudUserUseCase.updateUser(id, model);
        UserResponseDto response = mapper.toResponse(updated);
        return ResponseEntity.ok(ResponseBody.success("Usuario actualizado exitosamente", response));
    }

    @DeleteMapping("/deleted-user/{id}")
    public ResponseEntity<ResponseBody<Void>> deletedUser(@PathVariable Long id) {
        crudUserUseCase.deleteById(id);
        return ResponseEntity.ok(ResponseBody.success("Usuario eliminado exitosamente", null));
    }

    @GetMapping("/paginated")
    public ResponseEntity<ResponseBody<UserPageResponseDto>> listPage(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size,
            @RequestParam(value = "sortBy", defaultValue = "modifiedDate") String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "DESC") Sort.Direction sortDir) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDir, sortBy));
        Page<UserModel> pageResult = pageListUserUseCase.findAllPaginated(pageable);
        UserPageResponseDto response = mapper.toPageResponse(pageResult);
        return ResponseEntity.ok(ResponseBody.success("Usuarios paginados exitosamente", response));
    }
}
