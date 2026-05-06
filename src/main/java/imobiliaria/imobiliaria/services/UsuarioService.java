package imobiliaria.imobiliaria.services;

import imobiliaria.imobiliaria.dtos.UsuarioRequestDTO;
import imobiliaria.imobiliaria.dtos.UsuarioResumoDTO;
import imobiliaria.imobiliaria.models.Usuario;
import imobiliaria.imobiliaria.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Transactional
    public UsuarioResumoDTO cadastrar(UsuarioRequestDTO request) {

        // Regra de negócio: Não permitir e-mails duplicados
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Já existe um usuário cadastrado com este e-mail.");
        }

        // Mapeamento manual: RequestDTO -> Entidade
        Usuario usuario = new Usuario();
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(request.senha());

        if(request.role() != null && !request.role().isBlank()){
            usuario.setRole(request.role());
        } else {
            usuario.setRole("PROPRIETARIO");
        }


        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return new UsuarioResumoDTO(
                usuarioSalvo.getId(),
                usuarioSalvo.getNome(),
                usuarioSalvo.getEmail()
        );
    }
}