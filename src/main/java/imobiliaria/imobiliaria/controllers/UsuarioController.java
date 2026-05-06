package imobiliaria.imobiliaria.controllers;

import imobiliaria.imobiliaria.dtos.UsuarioRequestDTO;
import imobiliaria.imobiliaria.dtos.UsuarioResumoDTO;
import imobiliaria.imobiliaria.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResumoDTO> cadastrar(@RequestBody @Valid UsuarioRequestDTO request) {

        UsuarioResumoDTO response = usuarioService.cadastrar(request);


        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }
}