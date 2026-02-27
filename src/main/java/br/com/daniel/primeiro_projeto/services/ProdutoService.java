package br.com.daniel.primeiro_projeto.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.daniel.primeiro_projeto.model.Produto;
import br.com.daniel.primeiro_projeto.repositories.ProdutoRepository;
@Service
public class ProdutoService {
	@Autowired
	private ProdutoRepository repository;
	
	public List<Produto> listarProdutos(){
		return repository.findAll();
		}
	public Produto buscarPorId(Long id) {
		return repository.findById(id).get();
	}
	public String criarProduto(Produto produto) {
		repository.save(produto);
		return "O Produto foi registrado";
	}
	public String editarProduto(Long id, Produto produto) {
		Produto response = buscarPorId(id);
		if(produto.getNome()!= null) {
			response.setNome(produto.getNome());
		}
		if(produto.getMarca()!=null) {
			response.setMarca(produto.getMarca());
		}
		if(produto.getValor()!=null) {
			response.setValor(produto.getValor());
		}
		if(produto.getQntEstoque() != null) {
		response.setQntEstoque(produto.getQntEstoque());	
		}
		if(produto.getCodBarras()!=null) {
			response.setCodBarras(produto.getCodBarras());
		}
		repository.save(response);
		return "Os dados do produto foram alterados";
	}
	public String excluirProduto(Long id) {
		Produto response = buscarPorId(id);
		repository.delete(response);
		return "O produto foi excluido com sucesso!";
	}
}
