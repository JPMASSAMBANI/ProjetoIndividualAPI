package org.serratec.projeto_individual.entity;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "artista")
public class Artista {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description="Identificador unico do Artista")
	private Long id;
	
	@Column
	@NotBlank(message = "Obrigatorio preencher o nome")
	@Schema(description="Nome completo do Artista")
	private String nome;
	
	@Column
	@NotBlank(message = "Obrigatorio preencher a nacionalidade")
	@Schema(description="Nacionalidade do Artista")
	private String nacionalidade;
	
	@ManyToMany(mappedBy = "artistas")
	@Schema(description="Lista de Músicas associadas a este Artista")
    private List<Musica> musicas;

    public Artista() {
        super();
    }
	
	public Artista(Long id, String nome, String nacionalidade, List<Musica> musicas) {
		super();
		this.id = id;
		this.nome = nome;
		this.nacionalidade = nacionalidade;
		this.musicas = musicas;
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

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public List<Musica> getMusicas() {
		return musicas;
	}

	public void setMusicas(List<Musica> musicas) {
		this.musicas = musicas;
	}
	 
	
}