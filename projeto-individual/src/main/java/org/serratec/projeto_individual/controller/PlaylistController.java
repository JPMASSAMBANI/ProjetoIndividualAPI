package org.serratec.projeto_individual.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.projeto_individual.entity.Playlist;
import org.serratec.projeto_individual.repository.PlaylistRepository;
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
@RequestMapping("/playlists")
public class PlaylistController {

	@Autowired
	private PlaylistRepository playlistRepository;
	
	@Operation(summary="Listar Playlists", description="Retorna uma lista de Playlists")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Playlists listadas com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping
	public ResponseEntity<List<Playlist>> listar(){
		return ResponseEntity.ok(playlistRepository.findAll());
	}
	
	@Operation(summary="Buscar Playlist por ID", description="Retorna uma Playlist específica")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Playlist encontrada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@GetMapping("/{id}")
	public ResponseEntity<Playlist> listarPorId(@PathVariable Long id){
		Optional<Playlist> playlist = playlistRepository.findById(id);
		if(!playlist.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(playlist.get());
	}
	
	@Operation(summary="Criar uma nova Playlist", description="Adiciona uma nova Playlist ao sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Playlist criada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<Playlist> inserir(@Valid @RequestBody Playlist playlist){
		return ResponseEntity.ok(playlistRepository.save(playlist));
	}
	
	@Operation(summary="Atualizar Playlist", description="Atualiza os dados de uma Playlist existente")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Playlist atualizada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@PutMapping("/{id}")
	public ResponseEntity<Playlist> atualizar(@RequestBody Playlist playlist, @PathVariable Long id) {
		Optional<Playlist> playlistOP = playlistRepository.findById(id);
		if(!playlistOP.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		playlist.setId(id);
		playlistRepository.save(playlist);
		return ResponseEntity.ok(playlist);
	}
	
	@Operation(summary="Deletar Playlist", description="Remove uma Playlist do sistema")
	@ApiResponses(value= {
	@ApiResponse(responseCode="200", description="Playlist deletada com sucesso"),
	@ApiResponse(responseCode="401", description="Erro de autenticação"),
	@ApiResponse(responseCode="403", description="Não há permissão para acessar o recurso"),
	@ApiResponse(responseCode="404", description="Recurso não encontrado"),
	@ApiResponse(responseCode="505", description="Exceção interna da aplicação")
	})
	@DeleteMapping("/{id}") 
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if(!playlistRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		playlistRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}