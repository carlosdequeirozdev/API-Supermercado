package br.com.supermarket.v1.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private String status;
    private Double total;
    //Relacao que significa que cada venda tera uma sede
    @ManyToOne
    private Branch branch;

    @OneToMany(mappedBy = "sale")
    private List<SaleDetail> detail = new ArrayList<>();

}
