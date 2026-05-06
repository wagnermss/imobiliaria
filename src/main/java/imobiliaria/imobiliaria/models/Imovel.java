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
    private String endereco;

    @Column(nullable = false)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoImovel tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusImovel status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FinalidadeImovel finalidade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proprietario_id", nullable = false)
    private Usuario proprietario;
}