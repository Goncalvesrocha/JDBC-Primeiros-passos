package jbdc.restaurant.demo;

import jbdc.restaurant.persistence.*;
import jbdc.restaurant.persistence.entity.Cliente;
import jbdc.restaurant.persistence.entity.ItemPedido;
import jbdc.restaurant.persistence.entity.Pedido;
import org.flywaydb.core.Flyway;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();
        ItemPedidoDAO itemPedidoDAO = new ItemPedidoDAO();
        RelatorioDAO relatorioDAO = new RelatorioDAO();

        try(var connection = ConnectionUtil.getConnection())
        {
            System.out.println("Conectou!");
        }catch(SQLException ex){
            ex.printStackTrace();
        }

        var flyway = Flyway.configure().
                dataSource("jdbc:mysql://localhost:3306/TESTE","TESTE", "TESTE").
                load();
        flyway.migrate();

            //INSERINDO NO BANCO
        var cliente1 = new Cliente();
        cliente1.setCpf("111.111.111-11");
        cliente1.setNome("Joao");
        cliente1.setTelefone("11911111111");
        cliente1.setEmail("joao@email.com");
        clienteDAO.insert(cliente1);

        var cliente2 = new Cliente();
        cliente2.setCpf("222.222.222-22");
        cliente2.setNome("Maria");
        cliente2.setTelefone("11922222222");
        cliente2.setEmail("maria@email.com");
        clienteDAO.insert(cliente2);

        var cliente3 = new Cliente();
        cliente3.setCpf("333.333.333-33");
        cliente3.setNome("Carlos");
        cliente3.setTelefone("11933333333");
        cliente3.setEmail("carlos@email.com");
        clienteDAO.insert(cliente3);

        var cliente4 = new Cliente();
        cliente4.setCpf("444.444.444-44");
        cliente4.setNome("Ana");
        cliente4.setTelefone("11944444444");
        cliente4.setEmail("ana@email.com");
        clienteDAO.insert(cliente4);


        var pedido1 = new Pedido();
        pedido1.setValorTotal(new BigDecimal("100.50"));
        pedido1.setDataPedido(LocalDateTime.now());
        pedido1.setCpf_cliente("111.111.111-11");
        pedidoDAO.insert(pedido1);

        var pedido2 = new Pedido();
        pedido2.setValorTotal(new BigDecimal("250.00"));
        pedido2.setDataPedido(LocalDateTime.now());
        pedido2.setCpf_cliente("222.222.222-22");
        pedidoDAO.insert(pedido2);

        var pedido3 = new Pedido();
        pedido3.setValorTotal(new BigDecimal("75.90"));
        pedido3.setDataPedido(LocalDateTime.now());
        pedido3.setCpf_cliente("333.333.333-33");
        pedidoDAO.insert(pedido3);

        var pedido4 = new Pedido();
        pedido4.setValorTotal(new BigDecimal("300.00"));
        pedido4.setDataPedido(LocalDateTime.now());
        pedido4.setCpf_cliente("444.444.444-44");
        pedidoDAO.insert(pedido4);



        var item1 = new ItemPedido();
        item1.setItem("Parmegiana");
        item1.setValorUnitario(new BigDecimal("25.00"));
        item1.setQuantidade(1);
        item1.setId_pedido(1L);
        itemPedidoDAO.insert(item1);

        var item2 = new ItemPedido();
        item2.setItem("Feijoada");
        item2.setValorUnitario(new BigDecimal("40.00"));
        item2.setQuantidade(2);
        item2.setId_pedido(2L);
        itemPedidoDAO.insert(item2);

        var item3 = new ItemPedido();
        item3.setItem("Suco de Laranja");
        item3.setValorUnitario(new BigDecimal("9.00"));
        item3.setQuantidade(1);
        item3.setId_pedido(3L);
        itemPedidoDAO.insert(item3);

        var item4 = new ItemPedido();
        item4.setItem("Salgado");
        item4.setValorUnitario(new BigDecimal("5.00"));
        item4.setQuantidade(2);
        item4.setId_pedido(4L);
        itemPedidoDAO.insert(item4);

        var relatorio = new RelatorioDAO();
        relatorio.listarPedidosComItens();
    }

}
