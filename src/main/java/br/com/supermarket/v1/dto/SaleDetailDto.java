package br.com.supermarket.v1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SaleDetailDto {
    private Long id;
    private String productName;
    private Integer quantityProduct;
    private Double price;
    private Double subtotal;
}
