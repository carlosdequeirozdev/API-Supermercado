package br.com.supermarket.v1.mapper;

import br.com.supermarket.v1.dto.BranchDTO;
import br.com.supermarket.v1.dto.ProductDTO;
import br.com.supermarket.v1.dto.SaleDTO;
import br.com.supermarket.v1.dto.SaleDetailDTO;
import br.com.supermarket.v1.model.Branch;
import br.com.supermarket.v1.model.Product;
import br.com.supermarket.v1.model.Sale;

import java.util.stream.Collectors;

public class Mapper {

    //Mapeamento de Product a ProductDTO
    public static ProductDTO toDTO(Product product){
        if(product ==null) return null;

        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .price(product.getPrice())
                .stock(product.getStock())
                .build();
    }
    //Mapeamento de Branch a BranchDTO
    public static BranchDTO toDTO(Branch branch){
        if(branch == null) return null;

        return BranchDTO.builder()
                .id(branch.getId())
                .name(branch.getName())
                .adress(branch.getAdress())
                .build();
    }
    //Mapeamento de Sale a SaleDTO
    public static SaleDTO toDTO(Sale sale){
        if(sale == null) return null;

        var detail = sale.getDetail().stream()
                        .map(det -> SaleDetailDTO.builder()
                        .id(det.getProduct().getId())
                        .productName(det.getProduct().getName())
                        .quantityProduct(det.getQuantityProduct())
                        .price(det.getPrice())
                        .subtotal(det.getPrice() * det.getQuantityProduct())
                        .build()).collect(Collectors.toList());

        var total = detail.stream()
                .map(SaleDetailDTO::getSubtotal)
                .reduce(0.0, Double::sum);

        return SaleDTO.builder()
                .id(sale.getId())
                .date(sale.getDate())
                .idBrunch(sale.getBranch().getId())
                .status(sale.getStatus())
                .detail(detail)
                .total(total)
                .build();

    }

}
