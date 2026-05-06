package imobiliaria.imobiliaria.dtos;
import imobiliaria.imobiliaria.enums.FinalidadeImovel;
import imobiliaria.imobiliaria.enums.StatusImovel;
import imobiliaria.imobiliaria.enums.TipoImovel;

import java.math.BigDecimal;

public record ImovelResponseDTO(
        Long id,
        String endereco,
        BigDecimal valor,
        TipoImovel tipo,
        StatusImovel status,
        FinalidadeImovel finalidade,
        UsuarioResumoDTO proprietario
) {}
