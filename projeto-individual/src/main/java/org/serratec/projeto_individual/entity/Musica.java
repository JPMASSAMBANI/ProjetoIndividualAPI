package org.serratec.projeto_individual.entity;


import java.util.List;

import org.serratec.projeto_individual.enums.Genero;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "musica")
public class Musica {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description="Identificador unico da Música")
	private Long id;
	
	@Column
	@NotBlank(message = "Obrigatorio preencher o título")
	@Schema(description="Título da Música")
	private String titulo;
	
	@Column
	@NotNull(message = "Obrigatorio preencher a duração em minutos")
	@Schema(description="Duração da Música em minutos")
	private Integer minutos;
	
	@Column
	@NotNull(message = "Obrigatorio preencher o gênero musical")
	@Schema(description="Gênero musical da Música")
	private Genero genero; 
	
	
	@ManyToMany
    @JoinTable(
        name = "musica_artista", 
        joinColumns = @JoinColumn(name = "musica_id"),
        inverseJoinColumns = @JoinColumn(name = "id_artista") 
    )
	@Schema(description="Lista de Artistas que performam a Música")
	private List<Artista> artistas;

    public Musica() {
        super();
    }
	
	public Musica(Long id, String titulo, Integer minutos, Genero genero, List<Artista> artistas) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.minutos = minutos;
		this.genero = genero;
		this.artistas = artistas;
	}

	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getMinutos() {
		return minutos;
	}

	public void setMinutos(Integer minutos) {
		this.minutos = minutos;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}
	
	public List<Artista> getArtistas() {
        return artistas;
    }

    public void setArtistas(List<Artista> artistas) {
        this.artistas = artistas;
    }
}