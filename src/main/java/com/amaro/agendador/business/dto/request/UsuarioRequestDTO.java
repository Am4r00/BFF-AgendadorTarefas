package com.amaro.agendador.business.dto.request;

import com.amaro.agendador.business.dto.response.EnderecoResponseDTO;
import com.amaro.agendador.business.dto.response.TelefoneResponseDTO;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioRequestDTO {

    private String nome;
    private String email;
    private String senha;
    private List<EnderecoResponseDTO> enderecos;
    private List<TelefoneResponseDTO> telefones;

}
