package jbdc.restaurant.persistence.entity;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class ItemPedido {

    private Long id;

    private String item;

    private BigDecimal valorUnitario;

    private int quantidade;

    private Long id_pedido;

}
