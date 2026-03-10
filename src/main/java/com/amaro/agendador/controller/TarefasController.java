package com.amaro.agendador.controller;

import com.amaro.agendador.business.Service.TarefasService;
import com.amaro.agendador.business.dto.request.TarefasRequestDTO;
import com.amaro.agendador.business.dto.response.TarefasResponseDTO;
import com.amaro.agendador.infrastructure.enums.Status;
import com.amaro.agendador.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("tarefas")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Funcionalidades das tarefas sendo criar, editar, buascar etc")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefasController {
    private final TarefasService tarefasService;


    @PostMapping
    @Operation(summary = "Criar tarefas ", description = "Esse endpoint é para criar uma nova tarefa ")
    @ApiResponse(responseCode = "200", description = "Tarefa Criada")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasResponseDTO> criarTarefa(@RequestHeader(name = "Authorization", required = false)  String token,
                                                          @RequestBody TarefasRequestDTO dto){
        return ResponseEntity.ok(tarefasService.criarTarefa(token,dto));
    }

    @GetMapping("/eventos")
    @Operation(summary = "Buscar Tarefas", description = "Buscar tarefas por data determinada")
    @ApiResponse(responseCode = "200", description = "Tarefas achadas com suscesso")
    @ApiResponse(responseCode = "404", description = "tarefa  não encontrada")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<List<TarefasResponseDTO>> buscarTarefasPorData(
            @RequestParam @DateTimeFormat(iso= DateTimeFormat.ISO.DATE_TIME)LocalDateTime comeco,
            @RequestParam @DateTimeFormat(iso= DateTimeFormat.ISO.DATE_TIME)LocalDateTime fim,
            @RequestHeader(name = "Authorization", required = false)  String token){
        return ResponseEntity.ok(tarefasService.buscarTarefaPorDatas(comeco,fim,token));
    }

    @GetMapping()
    @Operation(summary = "Buscar Tarefas por email", description = "Buscar tarefas por email determinado")
    @ApiResponse(responseCode = "200", description = "Tarefas achadas com suscesso")
    @ApiResponse(responseCode = "404", description = "tarefa  não encontrada")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<List<TarefasResponseDTO>> buscarTarefasPorEmail(@RequestHeader(name = "Authorization" , required = false)  String token){
        return ResponseEntity.ok(tarefasService.buscarTarefaPorEmail(token));
    }

    @DeleteMapping
    @Operation(summary = "Buscar Tarefas por ID", description = "Buscar tarefas por id")
    @ApiResponse(responseCode = "200", description = "Tarefa encontrada com suscesso")
    @ApiResponse(responseCode = "404", description = "tarefa não encontrada")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<Void> deletarTarefaPorId(@RequestParam("id") String  id,
                                                   @RequestHeader(name = "Authorization", required = false)  String token){
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Alterar Status da tarefa", description = "Alterar status da tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa alterada  com suscesso")
    @ApiResponse(responseCode = "404", description = "tarefa  não encontrada")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasResponseDTO> alterarStatusTarefa(@RequestParam("status") Status status,
                                                                  @RequestParam("id")String id,
                                                                  @RequestHeader(name = "Authorization", required = false)  String token){
        return ResponseEntity.ok(tarefasService.alterarStatus(status, id,token));
    }

    @PutMapping
    @Operation(summary = "alterar Tarefas", description = "alterar tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefas modificadas com suscesso")
    @ApiResponse(responseCode = "404", description = "tarefas  não encontrada")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasResponseDTO> alterarTarefa(@RequestBody TarefasResponseDTO tarefasResponseDTO,
                                                            @RequestParam("id") String id,
                                                            @RequestHeader(name = "Authorization", required = false)  String token){
        return ResponseEntity.ok(tarefasService.atualizarTarefa(tarefasResponseDTO, id,token));
    }
}
