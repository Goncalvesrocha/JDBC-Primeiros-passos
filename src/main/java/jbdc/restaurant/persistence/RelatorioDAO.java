package jbdc.restaurant.persistence;

import java.sql.SQLException;


public class RelatorioDAO {

        public void listarPedidosComItens() {
            String sql = "SELECT c.nome, c.cpf, p.id AS pedido_id, p.valorTotal, p.dataPedido, " +
                    "i.item, i.valorUnitario, i.quantidade " +
                    "FROM cliente c " +
                    "JOIN pedido p ON p.cpf_cliente = c.cpf " +
                    "JOIN itempedido i ON i.id_pedido = p.id";

            try (
                    var connection = ConnectionUtil.getConnection();
                    var ps = connection.prepareStatement(sql)
            ) {
                var rs = ps.executeQuery();

                while (rs.next()) {

                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");
                    Long pedidoId = rs.getLong("pedido_id");
                    var valorTotal = rs.getBigDecimal("valorTotal");
                    var data = rs.getTimestamp("dataPedido");
                    String item = rs.getString("item");
                    var valorUnitario = rs.getBigDecimal("valorUnitario");
                    int quantidade = rs.getInt("quantidade");
                    System.out.println("\n----------------------------");
                    System.out.println("Cliente: " + nome);
                    System.out.println("CPF: " + cpf);
                    System.out.println("Pedido ID: " + pedidoId);
                    System.out.println("Valor Total: " + valorTotal);
                    System.out.println("Data: " + data);
                    System.out.println("Item: " + item);
                    System.out.println("Valor Unitario: " + valorUnitario);
                    System.out.println("Quantidade: " + quantidade);
                    System.out.println("----------------------------");
                }

            } catch (SQLException ex) {
                System.err.println("Erro ao acessar o banco: " + ex.getMessage());
            }
        }
    }

