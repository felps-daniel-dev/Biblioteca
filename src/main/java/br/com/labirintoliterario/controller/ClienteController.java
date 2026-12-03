package br.com.labirintoliterario.controller;

import br.com.labirintoliterario.dto.ClienteRequestDTO;
import br.com.labirintoliterario.dto.ClienteResponseDTO;
import br.com.labirintoliterario.service.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name= "Clientes", description = "Todo o CRUD de clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @PostMapping
    @Operation(summary = "Novo cliente", description = "Registra um novo cliente")
    @ApiResponse(responseCode = "201", description = "Cliente criado com Sucesso!")
    public ClienteResponseDTO criar(@RequestBody ClienteRequestDTO dto) {
        return service.criar(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca cliente por ID", description = "Retorna os detalhes de um response de um cliente ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sucesso!"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "400", description = "ID fornecido é inválido")
    })
    public ClienteResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar informações do cliente", description = "Atualiza todas as informações do cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sucesso!"),
            @ApiResponse(responseCode = "404", description = "Não há clientes!"),
            @ApiResponse(responseCode = "400", description = "ID fornecido é inválido")
    })
    public ClienteResponseDTO atualizar(@PathVariable Long id,
                                        @RequestBody ClienteRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir Cliente", description = "Exclui um cliente ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Momento foi excluido com Sucesso!"),
            @ApiResponse(responseCode = "404", description = "Momento não encontrado")
    })
    //@PreAuthorize("#usuario_id == authentication.principal.id")  vai fazer a segurança de um usuario não acessar as informações do outro
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @GetMapping("/")
    @Operation(summary = "Lista todos os Momentos", description = "Lista todos os momentos existentes com ou tem filtro(Titulo, Data Inicial, Data Final)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sucesso!"),
            @ApiResponse(responseCode = "404", description = "Não há Momentos!"),
            @ApiResponse(responseCode = "500", description = "Atualize a página!")
    })
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes(){
        return ResponseEntity.ok(service.listarClientes());
    }
}