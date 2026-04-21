package com.dev.user_service.controller;

import com.dev.user_service.DTO.*;
import com.dev.user_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @Operation(description = "Endpoint responsável por criar um novo usuário e retornar os dados do usuário criado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuário criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    ResponseEntity<ResponseUserDTO> createUser(@RequestBody @Valid CreateUserDTO userDTO) {
        ResponseUserDTO user =  userService.createUser(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @GetMapping("/{id}")
    @Operation(description = "Endpoint responsável por buscar um usuário pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    ResponseEntity<ResponseUserDTO> getUserById(@PathVariable("id") UUID id) {
        ResponseUserDTO user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/email")
    @Operation(description = "Endpoint responsável por buscar um usuário pelo email e retornar as credenciais de autenticação")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso - retorna email e senha criptografada"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida - email não fornecido"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado com o email fornecido"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    ResponseEntity<ResponseUserAuthDTO> getUserByEmail(@ModelAttribute @Valid EmailRequestDTO emailRequestDTO) {
        ResponseUserAuthDTO user = userService.getUserByEmail(emailRequestDTO.email());
        return ResponseEntity.ok(user);
    }


    @GetMapping()
    @Operation(description = "Endpoint responsável por listar todos os usuários cadastrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Nenhum usuário encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    ResponseEntity<List<ResponseUserDTO>> getUserById() {
        List<ResponseUserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PatchMapping("/{id}")
    @Operation(description = "Endpoint responsável por atualizar dados de um usuário específico (nome e/ou email)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida ou nenhum campo para atualizar"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    ResponseEntity<ResponseUserDTO> updateUserById(@PathVariable("id") UUID id,
                                                   @RequestBody @Valid UpdateUserDTO userDTO) {
        ResponseUserDTO user = userService.updateUser(id, userDTO);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    @Operation(description = "Endpoint responsável por deletar um usuário específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    ResponseEntity<Void> deleteUserById(@PathVariable("id") UUID id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }
}
