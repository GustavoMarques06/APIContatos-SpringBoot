package com.gustavo.apicontatos.service;

import com.gustavo.apicontatos.dto.ContatoRequestDTO;
import com.gustavo.apicontatos.dto.ContatoResponseDTO;
import com.gustavo.apicontatos.entity.Contato;
import com.gustavo.apicontatos.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContatoService {

    private final ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository) {
        this.contatoRepository = contatoRepository;
    }

    public ContatoResponseDTO criarContato(ContatoRequestDTO dto) {
        Contato contato = new Contato();
        contato.setNome(dto.getNome());
        contato.setEmail(dto.getEmail());
        contato.setTelefone(dto.getTelefone());

        Contato salvo = contatoRepository.save(contato);
        return toResponseDTO(salvo);
    }

    public List<ContatoResponseDTO> listarContatos() {
        return contatoRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ContatoResponseDTO buscarPorId(Long id) {
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado"));

        return toResponseDTO(contato);
    }

    public ContatoResponseDTO atualizarContato(Long id, ContatoRequestDTO dto) {
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado"));

        contato.setNome(dto.getNome());
        contato.setEmail(dto.getEmail());
        contato.setTelefone(dto.getTelefone());

        Contato atualizado = contatoRepository.save(contato);
        return toResponseDTO(atualizado);
    }

    public void deletarContato(Long id) {
        if (!contatoRepository.existsById(id)) {
            throw new RuntimeException("Contato não encontrado");
        }
        contatoRepository.deleteById(id);
    }
    private ContatoResponseDTO toResponseDTO(Contato contato) {
        return new ContatoResponseDTO(
                contato.getId(),
                contato.getNome(),
                contato.getEmail(),
                contato.getTelefone()
        );
    }
}
