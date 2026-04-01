package jbdc.restaurant.persistence.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Cliente {

    private String cpf;

    private String nome;

    private String telefone;

    private String email;

}
