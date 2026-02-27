package br.com.daniel.primeiro_projeto.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.daniel.primeiro_projeto.Exceptions.EmailJaExisteException;
import br.com.daniel.primeiro_projeto.Exceptions.NaoEncontradoException;
import br.com.daniel.primeiro_projeto.model.Usuario;
import br.com.daniel.primeiro_projeto.repositories.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired
	private UsuarioRepository repository;
	
	//GET
	public List<Usuario> listarUsuarios(){
	//	List<Usuario> lista = repository.findAll();
	//	return lista;
		return repository.findAll();
	}
	//GET BY id
	public Usuario buscarPorId(Long id) {
		return repository.findById(id)
		.orElseThrow(()-> new NaoEncontradoException("ID inválido! Usuário não encontrado"));
	}
	
	//POST
	public String criarUsuario(Usuario usuario) {
		
		if(repository.existsByEmail(usuario.getEmail())) {
			throw new EmailJaExisteException("Já existe outro usuário com o email:" + usuario.getEmail());
		}
		repository.save(usuario);
		return "Usuário cadastrado com sucesso!";
	}
	
	//PUT
	 public String editarUsuario(long id, Usuario usuario) {
		Usuario response = buscarPorId(id);
		if(usuario.getNome()  != null) {
			response.setNome(usuario.getNome());

		}
		if(usuario.getSenha()  != null) {
			response.setSenha(usuario.getSenha());
		}
		
		if(usuario.getEmail()  != null) {
			if(!usuario.getEmail().equals(response.getEmail()) && repository.existsByEmail(usuario.getEmail())) {
				throw new EmailJaExisteException("Já existe outro usuário com o email:" + usuario.getEmail());
			}
		response.setEmail(usuario.getEmail());
		}
		
		repository.save(response);
		return "Os dados do Usuário editado com sucesso";
	}
	/*
	response.setNome(usuario.getNome()!= null ? usuario.getNome():response.getNome());
	*/
	//delete
	public String excluirUsuario(long id) {
		Usuario response = buscarPorId(id);
		repository.delete(response);
		return "Usuário excluido com sucesso!";
	}
	
}
