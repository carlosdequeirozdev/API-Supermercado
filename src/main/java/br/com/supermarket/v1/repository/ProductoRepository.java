package br.com.supermarket.v1.repository;

import br.com.supermarket.v1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Product, Long> {

    //Para buscar um produto por nome
    Optional<Product> findByName(String name);
}
