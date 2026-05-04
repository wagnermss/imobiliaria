package imobiliaria.imobiliaria.models;

import imobiliaria.imobiliaria.enums.FinalidadeImovel;
import imobiliaria.imobiliaria.enums.StatusImovel;
import imobiliaria.imobiliaria.enums.TipoImovel;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "imoveis")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Imovel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String endereco; // Pode ser evoluído para uma entidade Endereco separada

    @Column(nullable = false)
    private BigDecimal valor; // BigDecimal é a melhor prática em Java para valores monetários

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoImovel tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusImovel status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FinalidadeImovel finalidade;

    // Relacionamento: Muitos imóveis podem pertencer a um mesmo proprietário
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proprietario_id", nullable = false)
    private Usuario proprietario;
}