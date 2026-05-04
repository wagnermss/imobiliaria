package imobiliaria.imobiliaria.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    // Podemos ter um enum para diferenciar PROPRIETARIO, CORRETOR, ADMIN, etc.
    @Column(nullable = false)
    private String role = "PROPRIETARIO";

    // Relacionamento: Um usuário pode ser dono de vários imóveis
    @OneToMany(mappedBy = "proprietario", cascade = CascadeType.ALL)
    private List<Imovel> imoveis;
}