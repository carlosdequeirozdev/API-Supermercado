package br.com.supermarket.v1.controller;

import br.com.supermarket.v1.dto.SaleDTO;
import br.com.supermarket.v1.model.Sale;
import br.com.supermarket.v1.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/sales")
public class SaleController {
    @Autowired
    private SaleService service;
    @GetMapping
    public ResponseEntity<List<SaleDTO>> getAllSale(){
        return ResponseEntity.ok(service.getAllSale());
    }
    @PostMapping
    public ResponseEntity<SaleDTO> createSale(@RequestBody SaleDTO dto){
        SaleDTO created = service.createSale(dto);
        return ResponseEntity.created(URI.create("/api/sales" + created.getId())).body(created);
    }
    @PutMapping("/{id}")
    public ResponseEntity<SaleDTO> updateSale(@PathVariable Long id,@RequestBody SaleDTO dto){
        return ResponseEntity.ok(service.updateSale(id,dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id){
        service.deleteSale(id);
        return ResponseEntity.noContent().build();
    }

}
