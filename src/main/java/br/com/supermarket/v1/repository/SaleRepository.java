package br.com.supermarket.v1.repository;

import br.com.supermarket.v1.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
}
