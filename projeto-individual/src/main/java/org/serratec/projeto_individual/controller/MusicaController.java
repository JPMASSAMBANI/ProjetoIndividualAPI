package org.serratec.projeto_individual.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.projeto_individual.entity.Musica;
import org.serratec.projeto_individual.repository.MusicaRepository;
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
@RequestMapping("/musicas")
public class MusicaController {

	@Autowired
	private MusicaRepository musicaRepository;
	
	@Operation(summary="Listar Músicas", description="Retorna uma lista de Músicas")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Músicas listadas com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping
	public ResponseEntity<List<Musica>> listar(){
		return ResponseEntity.ok(musicaRepository.findAll());
	}
	
	@Operation(summary="Buscar Música por ID", description="Retorna uma Música específica")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Música encontrada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping("/{id}")
	public ResponseEntity<Musica> listarPorId(@PathVariable Long id){
		Optional<Musica> musica = musicaRepository.findById(id);
		if(!musica.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(musica.get());
	}
	
	@Operation(summary="Criar uma nova Música", description="Adiciona uma nova Música ao sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Música criada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<Musica> inserir(@Valid @RequestBody Musica musica){
		return ResponseEntity.ok(musicaRepository.save(musica));
	}
	
	@Operation(summary="Atualizar Música", description="Atualiza os dados de uma Música existente")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Música atualizada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PutMapping("/{id}")
	public ResponseEntity<Musica> atualizar(@RequestBody Musica musica, @PathVariable Long id) {
		Optional<Musica> musicaOP = musicaRepository.findById(id);
		if(!musicaOP.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		musica.setId(id);
		musicaRepository.save(musica);
		return ResponseEntity.ok(musica);
	}
	
	@Operation(summary="Deletar Música", description="Remove uma Música do sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Música deletada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@DeleteMapping("/{id}") 
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if(!musicaRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		musicaRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}