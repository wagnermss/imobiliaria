package imobiliaria.imobiliaria.services;

import imobiliaria.imobiliaria.dtos.ImovelRequestDTO;
import imobiliaria.imobiliaria.dtos.ImovelResponseDTO;
import imobiliaria.imobiliaria.dtos.ImovelUpdateRequestDTO;
import imobiliaria.imobiliaria.dtos.UsuarioResumoDTO;
import imobiliaria.imobiliaria.models.Imovel;
import imobiliaria.imobiliaria.models.Usuario;
import imobiliaria.imobiliaria.repositories.ImovelRepository;
import imobiliaria.imobiliaria.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImovelService {

    private final ImovelRepository imovelRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public ImovelResponseDTO cadastrar(ImovelRequestDTO request) {

        Usuario proprietario = usuarioRepository.findById(request.proprietarioId())
                .orElseThrow(() -> new RuntimeException("Proprietário não encontrado com o ID: " + request.proprietarioId()));

        Imovel imovel = new Imovel();
        imovel.setEndereco(request.endereco());
        imovel.setValor(request.valor());
        imovel.setTipo(request.tipo());
        imovel.setStatus(request.status());
        imovel.setFinalidade(request.finalidade());
        imovel.setProprietario(proprietario);

        Imovel imovelSalvo = imovelRepository.save(imovel);

        return converterParaResponseDTO(imovelSalvo);
    }

    @Transactional(readOnly = true)
    public List<ImovelResponseDTO> buscarTodos() {
        return imovelRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ImovelResponseDTO buscarPorId(Long id) {
        Imovel imovel = imovelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Imóvel não encontrado com o ID: " + id));

        return converterParaResponseDTO(imovel);
    }

    @Transactional
    public ImovelResponseDTO atualizar(Long id, ImovelUpdateRequestDTO dto) {
        Imovel imovel = imovelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Imóvel não encontrado com o ID: " + id));

        Usuario proprietario = usuarioRepository.findById(dto.proprietarioId())
                .orElseThrow(() -> new RuntimeException("Proprietário não encontrado com o ID: " + dto.proprietarioId()));

        imovel.setEndereco(dto.endereco());
        imovel.setValor(dto.valor());
        imovel.setTipo(dto.tipo());
        imovel.setStatus(dto.status());
        imovel.setFinalidade(dto.finalidade());
        imovel.setProprietario(proprietario);

        Imovel imovelAtualizado = imovelRepository.save(imovel);

        return converterParaResponseDTO(imovelAtualizado);
    }

    @Transactional
    public void deletar(Long id) {
        Imovel imovel = imovelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Imóvel não encontrado com o ID: " + id));

        imovelRepository.delete(imovel);
    }

    private ImovelResponseDTO converterParaResponseDTO(Imovel imovel) {

        UsuarioResumoDTO usuarioDTO = new UsuarioResumoDTO(
                imovel.getProprietario().getId(),
                imovel.getProprietario().getNome(),
                imovel.getProprietario().getEmail()
        );

        return new ImovelResponseDTO(
                imovel.getId(),
                imovel.getEndereco(),
                imovel.getValor(),
                imovel.getTipo(),
                imovel.getStatus(),
                imovel.getFinalidade(),
                usuarioDTO
        );
    }
}
