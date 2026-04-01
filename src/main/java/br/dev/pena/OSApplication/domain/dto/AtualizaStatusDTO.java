package br.dev.pena.OSApiApplication.domain.dto;

import br.dev.pena.OSApiApplication.domain.model.StatusOrdemServico;
import jakarta.validation.constraints.NotNull;

public record AtualizaStatusDTO(
    
        @NotNull(message = "Status é obrigatório")
        StatusOrdemServico status
){}
