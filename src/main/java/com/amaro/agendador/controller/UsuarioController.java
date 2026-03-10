package com.amaro.agendador.controller;

import com.amaro.agendador.business.Service.UsuarioService;
import com.amaro.agendador.business.dto.request.EnderecoRequestDTO;
import com.amaro.agendador.business.dto.request.TelefoneRequestDTO;
import com.amaro.agendador.business.dto.request.UsuarioRequestDTO;
import com.amaro.agendador.business.dto.response.EnderecoResponseDTO;
import com.amaro.agendador.business.dto.request.LoginDTO;
import com.amaro.agendador.business.dto.response.TelefoneResponseDTO;
import com.amaro.agendador.business.dto.response.UsuarioResponseDTO;
import com.amaro.agendador.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuario", description = "Cadastro e funcionalidades de usuário")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping("/login")
    @Operation(summary = "Logar Usuários", description = "Para logar usuários")
    @ApiResponse(responseCode = "200", description = "Logado com suscesso")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public String login(@RequestBody LoginDTO loginDTO){
        return usuarioService.login(loginDTO);
    }

    @PostMapping
    @Operation(summary = "Salvar Usuários", description = "Criar um novo usuário ")
    @ApiResponse(responseCode = "200", description = "Usuario cadastrado com suscesso")
    @ApiResponse(responseCode = "400", description = "Usuario não foi cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(@RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioService.cadastrarUsuario(dto));
    }

    @GetMapping("/{email}")
    @Operation(summary = "buscar Usuário", description = "Busca um usuário pelo email ")
    @ApiResponse(responseCode = "200", description = "Usuario encontrado")
    @ApiResponse(responseCode = "404", description = "Usuario não foi encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuario(@PathVariable String email,
                                                            @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email,token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "deletar Usuários", description = "deletar um usuário ")
    @ApiResponse(responseCode = "200", description = "Usuario deletado com suscesso")
    @ApiResponse(responseCode = "404", description = "Usuario não foi deletar")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<Void> deletaPorEmail(@PathVariable String email,
                                               @RequestHeader(name = "Authorization", required = false) String token){
        usuarioService.deletarPorEmail(email,token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Operation(summary = "atualizar Usuário", description = "atualiza um usuário ")
    @ApiResponse(responseCode = "200", description = "Usuario atualizado com suscesso")
    @ApiResponse(responseCode = "400", description = "Usuario não foi atualizado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UsuarioResponseDTO> atualizarUser(@RequestBody UsuarioRequestDTO dto,
                                                            @RequestHeader(name = "Authorization", required = false) String token ){
        return ResponseEntity.ok(usuarioService.atualizarUser(token, dto));
    }

    @PutMapping("/endereco")
    @Operation(summary = "atualizar Endereço", description = "atualiza um endereço ")
    @ApiResponse(responseCode = "200", description = "Endereço atualizado com suscesso")
    @ApiResponse(responseCode = "404", description = "Endereço não foi atualizado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<EnderecoResponseDTO> atualizarEndereco (@RequestBody EnderecoRequestDTO dto,
                                                                  @RequestParam("id") Long id,
                                                                  @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(usuarioService.atualizarEndereco(id, dto,token));
    }

    @PutMapping("/telefone")
    @Operation(summary = "atualizar telefone", description = "atualiza um telefone ")
    @ApiResponse(responseCode = "200", description = "telefone atualizado com suscesso")
    @ApiResponse(responseCode = "404", description = "telefone não foi atualizado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TelefoneResponseDTO> atualizarTelefone(@RequestBody TelefoneRequestDTO dto,
                                                                 @RequestParam("id") Long id,
                                                                 @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(usuarioService.atualizarTelefone(id, dto,token));
    }

    @PostMapping("/endereco")
    @Operation(summary = "Salvar endereco", description = "Criar um novo endereço ")
    @ApiResponse(responseCode = "200", description = "endereço cadastrado com suscesso")
    @ApiResponse(responseCode = "404", description = "endereço não foi cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<EnderecoResponseDTO> cadastrarEndereco (@RequestBody EnderecoRequestDTO dto,
                                                                  @RequestHeader(name = "Authorization", required = false) String token ){
        return ResponseEntity.ok(usuarioService.cadastrarNovoEndereco(token, dto));
    }

    @PostMapping("/telefone")
    @Operation(summary = "Salvar telefone", description = "Criar um novo telefone ")
    @ApiResponse(responseCode = "200", description = "telefone cadastrado com suscesso")
    @ApiResponse(responseCode = "404", description = "telefone não foi cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TelefoneResponseDTO> cadastrarTelefone (@RequestBody TelefoneRequestDTO dto,
                                                                  @RequestHeader(name = "Authorization", required = false) String token ){
        return ResponseEntity.ok(usuarioService.cadastrarNovoTelefone(token, dto));
    }
}
