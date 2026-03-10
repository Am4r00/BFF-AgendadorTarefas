package com.amaro.agendador.business.Service;

import com.amaro.agendador.business.dto.request.TarefasRequestDTO;
import com.amaro.agendador.business.dto.response.TarefasResponseDTO;
import com.amaro.agendador.infrastructure.client.TarefaClient;
import com.amaro.agendador.infrastructure.enums.Status;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefaClient tarefaClient;

    public TarefasResponseDTO criarTarefa(String token, TarefasRequestDTO dto) {
        return tarefaClient.criarTarefa(token,dto);
    }

    public List<TarefasResponseDTO> buscarTarefaPorDatas(LocalDateTime comeco, LocalDateTime fim, String token) {
        return tarefaClient.buscarTarefasPorData(comeco,fim,token);
    }

    public List<TarefasResponseDTO> buscarTarefaPorEmail(String token) {
        return tarefaClient.buscarTarefaPorEmail(token);
    }

    public void deletarTarefa(String id, String token) {
        tarefaClient.deletarTarefaPorId(id,token);
    }

    public TarefasResponseDTO alterarStatus(Status status, String id, String token) {
        return tarefaClient.alterarStatusTarefa(status,id,token);
    }

    public TarefasResponseDTO atualizarTarefa(TarefasResponseDTO tarefasResponseDTO, String id, String token) {
       return tarefaClient.alterarTarefa(tarefasResponseDTO,id,token);
    }


}
