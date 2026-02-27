package br.com.daniel.primeiro_projeto.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity //Informa que é uma Entidae
public class Usuario {

	@Id // Informa que é identificador
	@GeneratedValue(strategy = GenerationType.IDENTITY) //id =1; id =2; ....
	private Long id;
	@Column(name="Nome_Usuario",nullable =false,length = 100)
	private String nome;
	private String senha;
	@Column(name="Email_Usuario",nullable =false,length = 50,unique = true)
	private String email;
	
	public Usuario() {}
	
	public Usuario(Long id, String nome,String senha , String email) {
	this.id =id;
	this.nome = nome;
	this.senha = senha;
	this.email = email;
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

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
}
