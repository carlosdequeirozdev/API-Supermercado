package br.com.supermarket.v1.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaleDetailDTO {
    private Long id;
    private String productName;
    private Integer quantityProduct;
    private Double price;
    private Double subtotal;
}
