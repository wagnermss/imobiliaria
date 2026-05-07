package imobiliaria.imobiliaria.services;

import imobiliaria.imobiliaria.dtos.UsuarioRequestDTO;
import imobiliaria.imobiliaria.dtos.UsuarioResumoDTO;
import imobiliaria.imobiliaria.dtos.UsuarioUpdateRequestDTO;
import imobiliaria.imobiliaria.models.Usuario;
import imobiliaria.imobiliaria.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

        return converterParaResumoDTO(usuarioSalvo);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResumoDTO> buscarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::converterParaResumoDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResumoDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));

        return converterParaResumoDTO(usuario);
    }

    @Transactional
    public UsuarioResumoDTO atualizar(Long id, UsuarioUpdateRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));

        usuarioRepository.findByEmail(dto.email())
                .filter(usuarioEncontrado -> !usuarioEncontrado.getId().equals(id))
                .ifPresent(usuarioEncontrado -> {
                    throw new RuntimeException("Já existe um usuário cadastrado com este e-mail.");
                });

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());

        Usuario usuarioAtualizado = usuarioRepository.save(usuario);

        return converterParaResumoDTO(usuarioAtualizado);
    }

    @Transactional
    public void deletar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));

        usuarioRepository.delete(usuario);
    }

    private UsuarioResumoDTO converterParaResumoDTO(Usuario usuario) {
        return new UsuarioResumoDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail()
        );
    }
}
