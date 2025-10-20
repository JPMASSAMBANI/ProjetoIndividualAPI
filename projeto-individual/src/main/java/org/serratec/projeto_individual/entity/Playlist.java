package org.serratec.projeto_individual.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "playlist")
public class Playlist {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description="Identificador unico da Playlist")
	private Long id;
	
	@Column
	@NotBlank(message = "Obrigatorio preencher o nome da playlist")
	@Schema(description="Nome da Playlist")
	private String nome;
	
	@Column
	@NotBlank(message = "Obrigatorio preencher a descrição")
	@Schema(description="Descrição detalhada da Playlist")
	private String descricao;
	
	@ManyToMany
    @JoinTable(
        name = "playlist_musica", 
        joinColumns = @JoinColumn(name = "id_playlist"),
        inverseJoinColumns = @JoinColumn(name = "id_musica") 
    )
	@Schema(description="Lista de Músicas contidas na Playlist")
    private List<Musica> musicas;
	
	@ManyToOne
	@JoinColumn(name = "id_usuario", nullable = false)
	@NotNull(message = "A Playlist deve estar associada a um Usuário.")
	@JsonIgnore
	@Schema(description="Usuário proprietário da Playlist")
	private Usuario usuario;

	
	public Playlist() {
		super();
	}

	
	
	public Playlist(Long id, String nome, String descricao, List<Musica> musicas, Usuario usuario) {
		super();
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.musicas = musicas;
		this.usuario = usuario;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public List<Musica> getMusicas() {
		return musicas;
	}

	public void setMusicas(List<Musica> musicas) {
		this.musicas = musicas;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

   
}