package imobiliaria.imobiliaria.dtos;

package imobiliaria.dtos;

// Retorna apenas dados públicos/básicos do proprietário
public record UsuarioResumoDTO(
        Long id,
        String nome,
        String email
) {}