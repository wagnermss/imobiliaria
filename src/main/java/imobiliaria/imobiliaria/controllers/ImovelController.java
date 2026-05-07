package imobiliaria.imobiliaria.controllers;

import imobiliaria.imobiliaria.dtos.ImovelRequestDTO;
import imobiliaria.imobiliaria.dtos.ImovelResponseDTO;
import imobiliaria.imobiliaria.dtos.ImovelUpdateRequestDTO;
import imobiliaria.imobiliaria.services.ImovelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/imoveis")
@RequiredArgsConstructor
public class ImovelController {

    private final ImovelService imovelService;

    @PostMapping
    public ResponseEntity<ImovelResponseDTO> cadastrar(@RequestBody @Valid ImovelRequestDTO request) {

        ImovelResponseDTO response = imovelService.cadastrar(request);


        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ImovelResponseDTO>> buscarTodos() {
        return ResponseEntity.ok(imovelService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImovelResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(imovelService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImovelResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid ImovelUpdateRequestDTO request
    ) {
        return ResponseEntity.ok(imovelService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        imovelService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
