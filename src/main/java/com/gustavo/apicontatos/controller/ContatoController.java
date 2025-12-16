package com.gustavo.apicontatos.controller;

import com.gustavo.apicontatos.dto.ContatoRequestDTO;
import com.gustavo.apicontatos.dto.ContatoResponseDTO;
import com.gustavo.apicontatos.service.ContatoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contatos")
@Tag(name = "Contatos", description = "gerenciador de contatos")
public class ContatoController {
    private final ContatoService contatoService;

    public ContatoController(ContatoService contatoService){
        this.contatoService = contatoService;
    }

    @PostMapping
    public ResponseEntity<ContatoResponseDTO> criarContato(@Valid @RequestBody ContatoRequestDTO dto){
        ContatoResponseDTO responseDTO = contatoService.criarContato(dto);
        return ResponseEntity.status(201).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<ContatoResponseDTO>> listarContatos(){
        return ResponseEntity.ok(contatoService.listarContatos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContatoResponseDTO> buscarPorId(@PathVariable long id){
        return ResponseEntity.ok(contatoService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarContato(@PathVariable long id){
        contatoService.deletarContato(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContatoResponseDTO> atualizarContato(@PathVariable Long id, @Valid @RequestBody ContatoRequestDTO dto) {
        return ResponseEntity.ok(contatoService.atualizarContato(id, dto));
    }
}
