package br.com.senaimg.Estoque.repository;

import br.com.senaimg.Estoque.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto,Long> {


    List<Produto> findByNomeContainingIgnoreCase(String nome);
}
