package imobiliaria.imobiliaria.dtos;
import imobiliaria.imobiliaria.enums.FinalidadeImovel;
import imobiliaria.imobiliaria.enums.StatusImovel;
import imobiliaria.imobiliaria.enums.TipoImovel;

import java.math.BigDecimal;

// Retorna os dados completos do imóvel junto com o resumo do proprietário
public record ImovelResponseDTO(
        Long id,
        String endereco,
        BigDecimal valor,
        TipoImovel tipo,
        StatusImovel status,
        FinalidadeImovel finalidade,
        UsuarioResumoDTO proprietario
) {}
