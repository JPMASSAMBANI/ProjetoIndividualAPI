package org.serratec.projeto_individual.entity;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "usuario")
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description="Identificador unico do Usuário")
	private Long id;
	
	@Column
	@NotBlank(message = "Obrigatorio preencher nome")
	@Schema(description="Nome do Usuário")
	private String nome;
	
	@Column(nullable = false)
	@Schema(description="Endereço de e-mail do Usuário (único)")
	private String email;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "id_perfil")
	@Schema(description="Dados de Perfil associados ao Usuário")
	private Perfil perfil;
	
	@OneToMany(mappedBy = "usuario")
	@Schema(description="Lista de Playlists criadas pelo Usuário")
	private List<Playlist> playlist;

	public Usuario() {
		super();
	}

	public Usuario(Long id, @NotBlank(message = "Obrigatorio preencher nome") String nome, String email, Perfil perfil,
			List<Playlist> playlist) {
		super();
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.perfil = perfil;
		this.playlist = playlist;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Perfil getPerfil() {
		return perfil;
	}

	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}

	public List<Playlist> getPlaylist() {
		return playlist;
	}

	public void setPlaylist(List<Playlist> playlist) {
		this.playlist = playlist;
	}

}