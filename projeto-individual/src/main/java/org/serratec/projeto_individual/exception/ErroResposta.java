package org.serratec.projeto_individual.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ErroResposta {

	public Integer status;
	public String menssagem;
	public LocalDateTime datHora;
	public List<String> Erros;
	public ErroResposta(Integer status, String menssagem, LocalDateTime datHora, List<String> erros) {
		super();
		this.status = status;
		this.menssagem = menssagem;
		this.datHora = datHora;
		Erros = erros;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public String getMenssagem() {
		return menssagem;
	}
	public void setMenssagem(String menssagem) {
		this.menssagem = menssagem;
	}
	public LocalDateTime getDatHora() {
		return datHora;
	}
	public void setDatHora(LocalDateTime datHora) {
		this.datHora = datHora;
	}
	public List<String> getErros() {
		return Erros;
	}
	public void setErros(List<String> erros) {
		Erros = erros;
	}
	
	
	
}
