package br.com.supermarket.v1.service;

import br.com.supermarket.v1.dto.ProductDTO;
import br.com.supermarket.v1.exception.NotFoundException;
import br.com.supermarket.v1.mapper.Mapper;
import br.com.supermarket.v1.model.Product;
import br.com.supermarket.v1.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private ProductoRepository productoRepository;

    public ProductService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }
    //metodo CREATE
    public ProductDTO createProduct(ProductDTO productoDto) {
         Product prod = Product.builder()
                .name(productoDto.getName())
                .category(productoDto.getCategory())
                .price(productoDto.getPrice())
                .stock(productoDto.getStock())
                .build();
         return Mapper.toDTO(productoRepository.save(prod));
    }

    //metodo READ
    public List<ProductDTO> getAllProducts(){
        return productoRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    //metodo UPDATE
    public ProductDTO editProduct(Long id, ProductDTO productDto) {
        Product prod = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("O produto nao existe!"));

        prod.setName(productDto.getName());
        prod.setCategory(productDto.getCategory());
        prod.setPrice(productDto.getPrice());
        prod.setStock(productDto.getStock());

        return Mapper.toDTO(productoRepository.save(prod));
    }

    //metodo DELETE
    public void deleteProduct(Long id){
        if(!productoRepository.existsById(id)){
            throw new NotFoundException("Produto nao encontrado para ser eliminado.");
        }
        productoRepository.deleteById(id);
    }
}
