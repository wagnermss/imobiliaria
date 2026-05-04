package imobiliaria.imobiliaria.dtos;


// Retorna apenas dados públicos/básicos do proprietário
public record UsuarioResumoDTO(
        Long id,
        String nome,
        String email
) {}