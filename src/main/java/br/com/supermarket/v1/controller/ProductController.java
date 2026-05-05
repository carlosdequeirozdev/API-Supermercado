package br.com.supermarket.v1.controller;

import br.com.supermarket.v1.dto.ProductDTO;
import br.com.supermarket.v1.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService service;

    @GetMapping
    public ResponseEntity<List<ProductDTO>>  getAllProducts(){
        List<ProductDTO> list = service.getAllProducts();
        return ResponseEntity.ok(list);
    }


    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO dto){
        ProductDTO save = service.createProduct(dto);
        return ResponseEntity.created(URI.create("/api/products" + save.getId())).body(save);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO dto){
        return ResponseEntity.ok(service.editProduct(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrroduct(@PathVariable Long id){
        service.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}
