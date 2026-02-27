package br.com.daniel.primeiro_projeto.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.daniel.primeiro_projeto.model.Produto;
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
