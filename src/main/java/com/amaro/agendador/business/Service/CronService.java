package com.amaro.agendador.business.Service;

import com.amaro.agendador.business.dto.request.LoginDTO;

import com.amaro.agendador.business.dto.response.TarefasResponseDTO;
import com.amaro.agendador.infrastructure.enums.Status;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Builder
@Slf4j
public class CronService {

    private final TarefasService tarefasService;
    private final EmailService emailService;
    private final UsuarioService usuarioService;

    @Value("${usuario.email}")
    private  static String email;

    @Value("${usuario.senha}")
    private static String senha;



    @Scheduled(cron = "${cron.horario}")
    public void buscarTarefaPorPeriodo(){
        log.info("INICIANDO TAREFA BUSCAR TAREFA POR PERIODO");
        String token = login(paraDTO());
        LocalDateTime horaAtual = LocalDateTime.now();
        LocalDateTime horaFuturaMaisCinco = LocalDateTime.now().plusHours(1);
        log.info("HORA QUE VAI PROCURAR HORA TUAL: " + horaAtual + " HORA FUTURA MAIS CINCO: " + horaFuturaMaisCinco );

        List<TarefasResponseDTO> listaTarefas =  tarefasService.buscarTarefaPorDatas(horaAtual,horaFuturaMaisCinco,token);
        log.info("TAREFAS ENCONTRADAS: " + listaTarefas);

        listaTarefas.forEach(tarefa -> {
            emailService.enviarEmail(tarefa);
            log.info("Tarefa enviada para o email: " + tarefa.getEmailUsuario());
            tarefasService.alterarStatus(Status.NOTIFICADO, tarefa.getId(),token);
        });
    }

    private String login(LoginDTO dto){
        return usuarioService.login(dto);
    }

    private LoginDTO paraDTO(){
        return LoginDTO.builder()
                .email(email)
                .senha(senha)
                .build();
    }
}
