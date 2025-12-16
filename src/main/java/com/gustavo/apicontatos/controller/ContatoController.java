package com.gustavo.apicontatos.controller;

import com.gustavo.apicontatos.entity.Contato;
import com.gustavo.apicontatos.service.ContatoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contatos")
public class ContatoController {
    private final ContatoService contatoService;

    public ContatoController(ContatoService contatoService){
        this.contatoService = contatoService;
    }

    @PostMapping
    public Contato criarContato(@Valid @RequestBody Contato contato){
        return contatoService.criarContato(contato);
    }

    @GetMapping
    public List<Contato> listarContatos(){
        return contatoService.listarContato();
    }

    @GetMapping("/{id}")
    public Contato buscarPorId(@PathVariable long id){
        return contatoService.buscarId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarContato(@PathVariable long id){
        contatoService.deletarContato(id);
    }

    @PutMapping("/{id}")
    public Contato atualizarContato(@PathVariable long id,@Valid @RequestBody Contato contatoatualizado){
        return contatoService.atualizarContato(id, contatoatualizado);
    }
}
