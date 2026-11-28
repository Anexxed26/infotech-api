package br.com.infotech.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.infotech.api.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}