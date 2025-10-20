package org.serratec.projeto_individual.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.projeto_individual.entity.Perfil;
import org.serratec.projeto_individual.repository.PerfilRepository;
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
@RequestMapping("/perfis")
public class PerfilController {

	@Autowired
	private PerfilRepository perfilRepository;
	
	@Operation(summary="Listar Perfis", description="Retorna uma lista de Perfis")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Perfis listados com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping
	public ResponseEntity<List<Perfil>> listar(){
		return ResponseEntity.ok(perfilRepository.findAll());
	}
	
	@Operation(summary="Buscar Perfil por ID", description="Retorna um Perfil específico")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Perfil encontrado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping("/{id}")
	public ResponseEntity<Perfil> listarPorId(@PathVariable Long id){
		Optional<Perfil> perfil = perfilRepository.findById(id);
		if(!perfil.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(perfil.get());
	}
	
	@Operation(summary="Criar um novo Perfil", description="Adiciona um novo Perfil ao sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Perfil criado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<Perfil> inserir(@Valid @RequestBody Perfil perfil){
		return ResponseEntity.ok(perfilRepository.save(perfil));
	}
	
	@Operation(summary="Atualizar Perfil", description="Atualiza os dados de um Perfil existente")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Perfil atualizado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PutMapping("/{id}")
	public ResponseEntity<Perfil> atualizar(@RequestBody Perfil perfil, @PathVariable Long id) {
		Optional<Perfil> perfilOP = perfilRepository.findById(id);
		if(!perfilOP.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		perfil.setId(id);
		perfilRepository.save(perfil);
		return ResponseEntity.ok(perfil);
	}
	
	@Operation(summary="Deletar Perfil", description="Remove um Perfil do sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Perfil deletado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@DeleteMapping("/{id}") 
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if(!perfilRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		perfilRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}