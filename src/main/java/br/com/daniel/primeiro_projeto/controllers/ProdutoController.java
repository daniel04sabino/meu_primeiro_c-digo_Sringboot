package br.com.daniel.primeiro_projeto.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.daniel.primeiro_projeto.model.Produto;
import br.com.daniel.primeiro_projeto.services.ProdutoService;
@RestController
@RequestMapping(value = "/produto")
public class ProdutoController {
	@Autowired
	private ProdutoService service;
	
	@GetMapping
	public List<Produto> listarProdutos(){
		return service.listarProdutos();
	}
	@GetMapping(value="/{id}")
	public Produto procurarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	@PostMapping
	public String criarProduto(@RequestBody Produto produto) {
		String response = service.criarProduto(produto);
		return response;
	}
	@PutMapping(value="/{id}")
	public String editarProduto(@PathVariable Long id,@RequestBody Produto produto) {
		String response = service.editarProduto(id, produto);
		return response;
	}
	@DeleteMapping(value="/{id}")
	public String excluirProduto(@PathVariable Long id) {
		String response = service.excluirProduto(id);
		return response;
	}
}
