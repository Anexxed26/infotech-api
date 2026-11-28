package br.com.infotech.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.infotech.api.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}