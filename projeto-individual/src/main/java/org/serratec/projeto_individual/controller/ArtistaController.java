package org.serratec.projeto_individual.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.projeto_individual.entity.Artista;
import org.serratec.projeto_individual.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/artista")
public class ArtistaController {

	@Autowired
	private ArtistaRepository artistarepository;
	
	@Operation(summary="Listar Artistas", description="Retorna uma lista de Artistas")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Artistas listados com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping
	public ResponseEntity<List<Artista>> listar(){
		return ResponseEntity.ok(artistarepository.findAll());
	}
	
	@Operation(summary="Buscar Artista por ID", description="Retorna um Artista específico")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Artista encontrado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping("/{id}")
	public ResponseEntity<Artista> listarPorId(@PathVariable Long id){
		Optional<Artista> artista = artistarepository.findById(id);
		if(!artista.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(artista.get());
	}
	
	@Operation(summary="Criar um novo Artista", description="Adiciona um novo Artista ao sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Artista criado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<Artista> inserir(@Valid @RequestBody Artista artista){
			
		return ResponseEntity.ok(artistarepository.save(artista));
	}
	
	@Operation(summary="Atualizar Artista", description="Atualiza os dados de um Artista existente")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Artista atualizado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PutMapping("/{id}")
	public ResponseEntity<Artista> atualizar(@RequestBody Artista artista, @PathVariable Long id) {
		
		Optional<Artista> artistaOP = artistarepository.findById(id);
		if(!artistaOP.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		artista.setId(id);
		artistarepository.save(artista);
		return ResponseEntity.ok(artista);
	}
	
	@Operation(summary="Deletar Artista", description="Remove um Artista do sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Artista deletado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@DeleteMapping("/{id}") 
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		
		if(!artistarepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		artistarepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

}