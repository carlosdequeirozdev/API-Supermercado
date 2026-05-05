package br.com.supermarket.v1.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaleDTO {

    //Detalhes da venda
    private Long id;
    private LocalDate date;
    private String status;

    //Dados da filial
    private Long idBrunch;

    //Lista de detalhes
    private List<SaleDetailDTO> detail;

    //Total da venda
    private Double total;

}
