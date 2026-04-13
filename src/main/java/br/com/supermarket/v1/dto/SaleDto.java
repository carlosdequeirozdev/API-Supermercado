package br.com.supermarket.v1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class SaleDto {

    //Detalhes da venda
    private Long id;
    private LocalDate date;
    private String status;

    //Dados da filial
    private Long idBrunch;

    //Lista de detalhes
    private List<SaleDetailDto> ditail;

    //Total da venda
    private Double total;

}
