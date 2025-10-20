package org.serratec.projeto_individual.entity;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "perfil")
public class Perfil {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description="Identificador unico do Perfil")
	private Long id;
	
	@Column(length = 20)
	@Size(max = 20, message = "Tamanho máximo (20)")
	@Schema(description="Número de telefone do Usuário")
	private String telefone;
	
	@Column(nullable = false)
	@NotNull(message = "Necessario preencher nascimento.")
	@Schema(description="Data de nascimento do Usuário")
	private LocalDate dataNascimento;
	
	
	public Perfil(Long id, @Size(max = 20, message = "Tamanho máximo (20)") String telefone,
			@NotNull(message = "Necessario preencher nascimento.") LocalDate dataNascimento) {
		super();
		this.id = id;
		this.telefone = telefone;
		this.dataNascimento = dataNascimento;
	}

	public Perfil() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
	
	
}