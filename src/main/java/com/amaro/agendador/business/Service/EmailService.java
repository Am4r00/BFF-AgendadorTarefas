package com.amaro.agendador.business.Service;

import com.amaro.agendador.business.dto.request.TarefasRequestDTO;
import com.amaro.agendador.business.dto.response.TarefasResponseDTO;
import com.amaro.agendador.infrastructure.client.NotificacaoClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class EmailService {

    private NotificacaoClient notificacaoClient;

    public void enviarEmail(TarefasResponseDTO dto) {
         notificacaoClient.enviarEmail(dto);
    }
}
