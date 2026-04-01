package jbdc.restaurant.persistence.entity;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Setter
@Getter
public class Pedido {

    private Long id;

    private BigDecimal valorTotal;

    private LocalDateTime dataPedido;

    private String cpf_cliente;
}
