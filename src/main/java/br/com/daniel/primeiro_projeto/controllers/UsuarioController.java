package br.com.daniel.primeiro_projeto.controllers;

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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import br.com.daniel.primeiro_projeto.model.Usuario;
import br.com.daniel.primeiro_projeto.services.UsuarioService;

@RestController
@RequestMapping(value = "/usuario")
// local host:8081/usuario
public class UsuarioController {
	
	@Autowired
	private UsuarioService service;
	
	//get listar todos os usuários
	@GetMapping
	public ResponseEntity<List<Usuario>>  listarUsuarios() {
		return ResponseEntity.status(HttpStatus.OK).body(service.listarUsuarios());
	}
	
	//Get buscar pelo id
	@GetMapping(value="/{id}")
	public ResponseEntity<Usuario> procurarPorId(@PathVariable Long id) {
		return ResponseEntity.status(200).body(service.buscarPorId(id));
	}
	//post
	@PostMapping
	public ResponseEntity<String> criarUsuario(@RequestBody Usuario usuario) {
	String response = service.criarUsuario(usuario);
	return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	//put editar
	@PutMapping(value = "/{id}")
	public ResponseEntity<String> editarUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
		String response = service.editarUsuario(id, usuario);
		return ResponseEntity.ok().body(response);
	}
	//delete apagar
	@DeleteMapping(value= "/{id}")
	public ResponseEntity<String> excluirUsuario(@PathVariable Long id) {
		String response = service.excluirUsuario(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
	}
	
}
