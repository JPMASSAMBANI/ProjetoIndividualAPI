package org.serratec.projeto_individual.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.projeto_individual.entity.Usuario;
import org.serratec.projeto_individual.repository.UsuarioRepository;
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
@RequestMapping("/usuarios")
public class UsuarioController {

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Operation(summary="Listar Usuários", description="Retorna uma lista de Usuários")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Usuários listados com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping
	public ResponseEntity<List<Usuario>> listar(){
		return ResponseEntity.ok(usuarioRepository.findAll());
	}
	
	@Operation(summary="Buscar Usuário por ID", description="Retorna um Usuário específico")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Usuário encontrado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> listarPorId(@PathVariable Long id){
		Optional<Usuario> usuario = usuarioRepository.findById(id);
		if(!usuario.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(usuario.get());
	}
	
	@Operation(summary="Criar um novo Usuário", description="Adiciona um novo Usuário ao sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Usuário criado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<Usuario> inserir(@Valid @RequestBody Usuario usuario){
		return ResponseEntity.ok(usuarioRepository.save(usuario));
	}
	
	@Operation(summary="Atualizar Usuário", description="Atualiza os dados de um Usuário existente")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Usuário atualizado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PutMapping("/{id}")
	public ResponseEntity<Usuario> atualizar(@RequestBody Usuario usuario, @PathVariable Long id) {
		Optional<Usuario> usuarioOP = usuarioRepository.findById(id);
		if(!usuarioOP.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		usuario.setId(id);
		usuarioRepository.save(usuario);
		return ResponseEntity.ok(usuario);
	}
	
	@Operation(summary="Deletar Usuário", description="Remove um Usuário do sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Usuário deletado com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@DeleteMapping("/{id}") 
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if(!usuarioRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		usuarioRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}