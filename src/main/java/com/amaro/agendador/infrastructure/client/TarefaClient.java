package com.amaro.agendador.infrastructure.client;

import com.amaro.agendador.business.dto.request.TarefasRequestDTO;
import com.amaro.agendador.business.dto.response.TarefasResponseDTO;
import com.amaro.agendador.infrastructure.enums.Status;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendado-tarefa", url = "${agendador-tarefa.url}")
@Component
public interface TarefaClient {

    @PostMapping
    TarefasResponseDTO criarTarefa(@RequestHeader("Authorization") String token,
                                   @RequestBody TarefasRequestDTO dto);

    @GetMapping("/eventos")
    List<TarefasResponseDTO> buscarTarefasPorData(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime comeco,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestHeader(value = "Authorization") String token);

    @GetMapping()
    List<TarefasResponseDTO> buscarTarefaPorEmail(@RequestHeader(value = "Authorization") String token);

    @DeleteMapping
    void deletarTarefaPorId(@RequestParam("id") String id,
                            @RequestHeader(value = "Authorization") String token);

    @PatchMapping
    TarefasResponseDTO alterarStatusTarefa(@RequestParam("status") Status status,
                                           @RequestParam("id") String id,
                                           @RequestHeader(value = "Authorization") String token);

    @PutMapping
    TarefasResponseDTO alterarTarefa(@RequestBody TarefasResponseDTO tarefasResponseDTO,
                                     @RequestParam("id") String id,
                                     @RequestHeader(value = "Authorization") String token);
}
