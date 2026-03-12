package com.amaro.agendador.infrastructure.client;

import com.amaro.agendador.business.dto.request.TarefasRequestDTO;
import com.amaro.agendador.business.dto.response.TarefasResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
@Component
public interface NotificacaoClient {
    @PostMapping
     void enviarEmail(@RequestBody TarefasResponseDTO dto);
}
