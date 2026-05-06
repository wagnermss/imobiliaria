package imobiliaria.imobiliaria.services;

import imobiliaria.imobiliaria.dtos.ImovelRequestDTO;
import imobiliaria.imobiliaria.dtos.ImovelResponseDTO;
import imobiliaria.imobiliaria.dtos.UsuarioResumoDTO;
import imobiliaria.imobiliaria.models.Imovel;
import imobiliaria.imobiliaria.models.Usuario;
import imobiliaria.imobiliaria.repositories.ImovelRepository;
import imobiliaria.imobiliaria.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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