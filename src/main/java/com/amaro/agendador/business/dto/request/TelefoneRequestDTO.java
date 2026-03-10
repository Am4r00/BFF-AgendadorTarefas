package com.amaro.agendador.business.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TelefoneRequestDTO {

    private String numero;
    private String ddd ;
}
