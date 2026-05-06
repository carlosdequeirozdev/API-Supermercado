package br.com.supermarket.v1.controller;

import br.com.supermarket.v1.dto.BranchDTO;
import br.com.supermarket.v1.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/branchs")
public class BranchController {
    @Autowired
    private BranchService service;

   @GetMapping
    public ResponseEntity<List<BranchDTO>> getAllBranchs(){
       return ResponseEntity.ok(service.getAllBranch());
   }

   @PostMapping
    public ResponseEntity<BranchDTO> createBranch(@RequestBody BranchDTO dto){
       BranchDTO created = service.createBranch(dto);
       return ResponseEntity.created(URI.create("/api/branchs" + created.getId())).body(created);
   }

   @PutMapping("/{id}")
    public ResponseEntity<BranchDTO> updateBranch(@PathVariable Long id, BranchDTO dto){
       return ResponseEntity.ok(service.editBranch(id, dto));
   }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBranch(@PathVariable Long id){
       service.deleteBranch(id);
       return ResponseEntity.noContent().build();
   }
}
