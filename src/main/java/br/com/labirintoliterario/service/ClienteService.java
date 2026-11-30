package br.com.labirintoliterario.service;

import br.com.labirintoliterario.dto.ClienteRequestDTO;
import br.com.labirintoliterario.dto.ClienteResponseDTO;
import br.com.labirintoliterario.entity.Cliente;
import br.com.labirintoliterario.mapper.ClienteMa;
import br.com.labirintoliterario.mapper.ClienteMapper;
import br.com.labirintoliterario.repository.ClienteRepository;
import br.com.labirintoliterario.repository.EmprestimoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Autowired
    private EmprestimoRepository emprestimoRepository;


    @Autowired
    private ClienteMapper clienteMapper;

    public ClienteResponseDTO criar(ClienteRequestDTO dto) {
        Cliente cliente = clienteMapper.toEntity(dto);

        Cliente salvo = repository.save(cliente);

        return clienteMapper.toResponse(salvo);
    }

    public ClienteResponseDTO buscarPorId(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        return clienteMapper.toResponse(cliente);
    }

    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEndereco(dto.getEndereco());

        Cliente atualizado = repository.save(cliente);

        return clienteMapper.toResponse(atualizado);
    }

    public void deletar(Long id) {

        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));

        if (emprestimoRepository.existsByCliente_Id(id)) {
            throw new IllegalArgumentException(
                    "Não é possível excluir um cliente que possui empréstimos.");
        }

        repository.delete(cliente);
    }

    public List<ClienteResponseDTO> listarClientes() {
        List<Cliente> clientes = repository.findAll();
        return clienteMapper.toResponseList(clientes);
    }
}