package br.com.supermarket.v1.service;

import br.com.supermarket.v1.dto.BranchDTO;
import br.com.supermarket.v1.exception.NotFoundException;
import br.com.supermarket.v1.mapper.Mapper;
import br.com.supermarket.v1.model.Branch;
import br.com.supermarket.v1.repository.BranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService {
    @Autowired
    private BranchRepository branchRepository;

    public BranchDTO createBranch(BranchDTO branchDto){
        Branch bran = Branch.builder()
                .name(branchDto.getName())
                .adress(branchDto.getAdress())
                .build();
        return Mapper.toDTO(branchRepository.save(bran));
    }

    public List<BranchDTO> getAllBranch(){
        return branchRepository.findAll()
                .stream().map(Mapper::toDTO).toList();
    }


    public BranchDTO editBranch(Long id, BranchDTO branchDto){
        Branch bran = branchRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Nenhuma filial encontrada."));
        bran.setName(branchDto.getName());
        bran.setAdress(branchDto.getAdress());
        return Mapper.toDTO(branchRepository.save(bran));
    }


    public void deleteBranch(Long id){
        if(!branchRepository.existsById(id)){
            throw new NotFoundException("Filial nao encontrada para ser eliminada.");
        }
        branchRepository.deleteById(id);
    }
}
