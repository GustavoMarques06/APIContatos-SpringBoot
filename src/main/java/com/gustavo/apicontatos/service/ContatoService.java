package com.gustavo.apicontatos.service;

import com.gustavo.apicontatos.entity.Contato;
import com.gustavo.apicontatos.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContatoService {
    private final ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository){
        this.contatoRepository = contatoRepository;
    }

    public Contato criarContato(Contato contato){
        contatoRepository.save(contato);
        return contato;
    }

    public List<Contato> listarContato(){
        return contatoRepository.findAll();
    }

    public Contato buscarId(long id){
        return contatoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado."));
    }
    public void deletarContato(long id){
        contatoRepository.deleteById(id);
    }

    public Contato atualizarContato(long id, Contato NovoContato){
       Contato contatoExistente = contatoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado."));

       contatoExistente.setNome(NovoContato.getNome());
       contatoExistente.setEmail(NovoContato.getEmail());
       contatoExistente.setTelefone(NovoContato.getTelefone());

       return contatoRepository.save(contatoExistente);
    }
}
