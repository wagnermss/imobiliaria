package imobiliaria.imobiliaria.dtos;

import imobiliaria.imobiliaria.enums.FinalidadeImovel;
import imobiliaria.imobiliaria.enums.StatusImovel;
import imobiliaria.imobiliaria.enums.TipoImovel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ImovelUpdateRequestDTO(
        @NotBlank(message = "O endereço é obrigatório")
        String endereco,

        @NotNull(message = "O valor é obrigatório")
        @Positive(message = "O valor deve ser maior que zero")
        BigDecimal valor,

        @NotNull(message = "O tipo do imóvel é obrigatório")
        TipoImovel tipo,

        @NotNull(message = "O status é obrigatório")
        StatusImovel status,

        @NotNull(message = "A finalidade é obrigatória")
        FinalidadeImovel finalidade,

        @NotNull(message = "O ID do proprietário é obrigatório")
        Long proprietarioId
) {}
