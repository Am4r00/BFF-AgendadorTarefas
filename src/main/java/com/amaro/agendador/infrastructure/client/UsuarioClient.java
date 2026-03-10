package com.amaro.agendador.infrastructure.client;


import com.amaro.agendador.business.dto.request.EnderecoRequestDTO;
import com.amaro.agendador.business.dto.request.TelefoneRequestDTO;
import com.amaro.agendador.business.dto.request.UsuarioRequestDTO;
import com.amaro.agendador.business.dto.response.EnderecoResponseDTO;
import com.amaro.agendador.business.dto.request.LoginDTO;
import com.amaro.agendador.business.dto.response.TelefoneResponseDTO;
import com.amaro.agendador.business.dto.response.UsuarioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
@Component
public interface UsuarioClient {

    @GetMapping("/usuario/{email}")
    UsuarioResponseDTO buscarUsuario(@PathVariable String email,
                                     @RequestHeader(value = "Authorization") String token);

    @PostMapping("/login")
    String login(@RequestBody LoginDTO loginDTO);


    @PostMapping
    UsuarioResponseDTO cadastrarUsuario(@RequestBody UsuarioRequestDTO dto);


    @DeleteMapping("/{email}")
    void deletaPorEmail(@PathVariable String email,
                        @RequestHeader(value = "Authorization") String token);

    @PutMapping
    UsuarioResponseDTO atualizarUser(@RequestBody UsuarioRequestDTO dto,
                                     @RequestHeader(value = "Authorization") String token);

    @PutMapping("/endereco")
    EnderecoResponseDTO atualizarEndereco(@RequestBody EnderecoRequestDTO dto,
                                          @RequestParam("id") Long id,
                                          @RequestHeader(value = "Authorization") String token);

    @PutMapping("/telefone")
    TelefoneResponseDTO atualizarTelefone(@RequestBody TelefoneRequestDTO dto,
                                          @RequestParam("id") Long id,
                                          @RequestHeader(value = "Authorization") String token);

    @PostMapping("/endereco")
    EnderecoResponseDTO cadastrarEndereco(@RequestBody EnderecoRequestDTO dto,
                                          @RequestHeader(value = "Authorization") String token);


    @PostMapping("/telefone")
    TelefoneResponseDTO cadastrarTelefone(@RequestBody TelefoneRequestDTO dto,
                                          @RequestHeader(value = "Authorization") String token);
}
