package com.amaro.agendador.business.Service;

import com.amaro.agendador.business.dto.request.EnderecoRequestDTO;
import com.amaro.agendador.business.dto.request.TelefoneRequestDTO;
import com.amaro.agendador.business.dto.request.UsuarioRequestDTO;
import com.amaro.agendador.business.dto.response.EnderecoResponseDTO;
import com.amaro.agendador.business.dto.request.LoginDTO;
import com.amaro.agendador.business.dto.response.TelefoneResponseDTO;
import com.amaro.agendador.business.dto.response.UsuarioResponseDTO;
import com.amaro.agendador.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient  usuarioClient;

    public UsuarioResponseDTO cadastrarUsuario(UsuarioRequestDTO dto){
        return usuarioClient.cadastrarUsuario(dto);
    }

    public String login(LoginDTO loginDTO){
        return usuarioClient.login(loginDTO);
    }

    public UsuarioResponseDTO buscarUsuarioPorEmail(String email, String token){
        return usuarioClient.buscarUsuario(email, token);
    }

    public void deletarPorEmail(String email,String token){
        usuarioClient.deletaPorEmail(email,token);
    }

    public UsuarioResponseDTO atualizarUser (String token, UsuarioRequestDTO dto){
        return usuarioClient.atualizarUser(dto,token);
    }

    public EnderecoResponseDTO atualizarEndereco(Long id, EnderecoRequestDTO dto, String token){
        return  usuarioClient.atualizarEndereco(dto,id,token);
    }

    public TelefoneResponseDTO atualizarTelefone(Long id, TelefoneRequestDTO dto, String token){
        return usuarioClient.atualizarTelefone(dto,id,token);
    }

    public EnderecoResponseDTO cadastrarNovoEndereco(String token, EnderecoRequestDTO dto){
        return usuarioClient.cadastrarEndereco(dto,token);
    }

    public TelefoneResponseDTO cadastrarNovoTelefone(String token, TelefoneRequestDTO dto){
        return usuarioClient.cadastrarTelefone(dto,token);
    }

}
