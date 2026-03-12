package com.amaro.agendador.controller;

import com.amaro.agendador.business.Service.EmailService;
import com.amaro.agendador.business.dto.response.TarefasResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/email")
public class EmailController {
    private final EmailService emailService;

    @PostMapping
    public ResponseEntity<Void> enviarEmail(@RequestBody TarefasResponseDTO dto){
        emailService.enviarEmail(dto);
       return ResponseEntity.ok().build();
    }
}
