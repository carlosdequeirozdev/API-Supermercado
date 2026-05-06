package br.com.supermarket.v1.service;

import br.com.supermarket.v1.dto.SaleDTO;
import br.com.supermarket.v1.dto.SaleDetailDTO;
import br.com.supermarket.v1.exception.NotFoundException;
import br.com.supermarket.v1.mapper.Mapper;
import br.com.supermarket.v1.model.Branch;
import br.com.supermarket.v1.model.Product;
import br.com.supermarket.v1.model.Sale;
import br.com.supermarket.v1.model.SaleDetail;
import br.com.supermarket.v1.repository.BranchRepository;
import br.com.supermarket.v1.repository.ProductoRepository;
import br.com.supermarket.v1.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class SaleService {
    @Autowired
    private SaleRepository saleRepository;
    @Autowired
    private BranchRepository branchRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public SaleDTO createSale(SaleDTO saleDTO){
        //Validacoes
        if(saleDTO == null) throw new RuntimeException("O valor nao deve ser nulo.");
        if(saleDTO.getIdBrunch() == null) throw new RuntimeException("Deve indicar a filial.");
        if(saleDTO.getDetail() == null || saleDTO.getDetail().isEmpty())
            throw new RuntimeException("Deve incluir pelo menosmum produto.");

        //Buscar a filial
        Branch b = branchRepository.findById(saleDTO.getIdBrunch()).orElse(null);
        if(b == null){
            throw new NotFoundException("Filial nao encontrada.");
        }
        //Criar a venda
        Sale s = new Sale();
        s.setDate(saleDTO.getDate());
        s.setStatus(saleDTO.getStatus());
        s.setBranch(b);
        s.setTotal(saleDTO.getTotal());

        //Lista de detalhes
        //Aqui estará os podutos
        List<SaleDetail> details = new ArrayList<>();

        for (SaleDetailDTO detailDTO : saleDTO.getDetail()){
            Product p = productoRepository.findByName(detailDTO.getProductName()).orElse(null);
                    if(p == null){
                        throw new RuntimeException("Produto nao encontrado" + detailDTO.getProductName());
                    }

        //Cria o detalhe de vendas
        SaleDetail saleDetail = new SaleDetail();
                    saleDetail.setProduct(p);
                    saleDetail.setPrice(detailDTO.getPrice());
                    saleDetail.setQuantityProduct(detailDTO.getQuantityProduct());
                    saleDetail.setSale(s);

                    details.add(saleDetail);
        }
        //Seteo a lista de detalhes
        s.setDetail(details);
        //persistir na BD
        saleRepository.save(s);

        SaleDTO saleOut = Mapper.toDTO(s);
        return saleOut;
    }


    public List<SaleDTO> getAllSale(){

        List<Sale> sales = saleRepository.findAll();
        List<SaleDTO> saleDTO = new ArrayList<>();

         SaleDTO dto;
         for (Sale s : sales){
             dto = Mapper.toDTO(s);
             saleDTO.add(dto);
         }

         return saleDTO;
    }

    public SaleDTO updateSale(Long id, SaleDTO saleDTO){
    Sale sale = saleRepository.findById(id).orElse(null);
    if (sale == null) throw new RuntimeException("Venda nao encontrada.");

    if (saleDTO.getDate()!=null){
        sale.setDate(saleDTO.getDate());
    }
    if (saleDTO.getStatus()!=null){
        sale.setStatus(saleDTO.getStatus());
    }
    if (saleDTO.getIdBrunch()!=null){
        Branch branch = branchRepository.findById(saleDTO.getIdBrunch()).orElse(null);
        if (branch == null) throw new NotFoundException("Filial nao encontrada.");

        sale.setBranch(branch);
    }
    saleRepository.save(sale);
    SaleDTO saleOut = Mapper.toDTO(sale);
    return saleOut;
    }

    public void deleteSale(Long id){
        if(!saleRepository.existsById(id)){
            throw new NotFoundException("Produto nao encontrado para ser eliminado.");
        }
        saleRepository.deleteById(id);
    }
}
