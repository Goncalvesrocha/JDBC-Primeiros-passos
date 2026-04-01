package jbdc.restaurant.persistence;

import jbdc.restaurant.persistence.entity.Cliente;
import jbdc.restaurant.persistence.entity.Pedido;

import java.math.BigInteger;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static java.time.ZoneOffset.UTC;

public class PedidoDAO {
    public void insert(final Pedido pedido){
        String sql = "INSERT INTO pedido(valorTotal, dataPedido, cpf_cliente) VALUES(?, ?, ?)";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement =  connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, String.valueOf(pedido.getValorTotal()));
            preparedStatement.setString(2, String.valueOf(pedido.getDataPedido()));
            preparedStatement.setString(3, String.valueOf(pedido.getCpf_cliente()));

            preparedStatement.executeUpdate();

            System.out.printf("Foram afetados %s registros na base de dados", preparedStatement.getUpdateCount());

        }catch(SQLException ex){
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public void update(final Pedido pedido){
        String sql = "UPDATE pedido SET valorTotal = ?, dataPedido = ?, cpf_cliente = ? WHERE id = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement =  connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, String.valueOf(pedido.getValorTotal()));
            preparedStatement.setString(2, String.valueOf(pedido.getDataPedido()));
            preparedStatement.setString(3, pedido.getCpf_cliente());

            preparedStatement.executeUpdate(sql);

            System.out.printf("Foram afetados %s registros na base de dados", preparedStatement.getUpdateCount());

        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public void delete(final Long id){
        String sql = "DELETE FROM pedido WHERE id = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement =  connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.executeUpdate(sql);
            System.out.printf("Foram afetados %s registros na base3 de dados", preparedStatement.getUpdateCount());
        }catch(SQLException ex){
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public List<Pedido> findAll(){
        String sql = "SELECT * FROM pedido";
        List<Pedido> pedidos = new ArrayList<>();
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement =  connection.prepareStatement(sql)
        ){
            preparedStatement.executeQuery();
            var resultSet = preparedStatement.getResultSet();
            while(resultSet.next()){
                var pedido = new Pedido();
                var dataPedidoInstant = resultSet.getTimestamp("dataPedido").toInstant();
                pedido.setId(resultSet.getLong("id"));
                pedido.setValorTotal(resultSet.getBigDecimal("valorTotal"));
                pedido.setDataPedido(OffsetDateTime.ofInstant(dataPedidoInstant, UTC).toLocalDateTime());
                pedido.setCpf_cliente(resultSet.getString("cpf_cliente"));
                pedidos.add(pedido);
            }

        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
        return pedidos;
    }

    public Pedido findByCpf(final Long id){
        Pedido pedido = new Pedido();
        String sql = "SELECT * FROM pedido WHERE id = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement = connection.prepareStatement(sql);
        ){
            preparedStatement.executeQuery();
            var resultSet = preparedStatement.getResultSet();
            if(resultSet.next()){
                pedido.setId(resultSet.getLong("id"));
                pedido.setValorTotal(resultSet.getBigDecimal("valorTotal"));
                pedido.setCpf_cliente(resultSet.getString("cpf_cliente"));
                var dataPedidoInstant = resultSet.getTimestamp("dataPedido").toInstant();
                pedido.setDataPedido(OffsetDateTime.ofInstant(dataPedidoInstant, UTC).toLocalDateTime());
            }
        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
        return pedido;
    }

    private String formatOffsetDateTime(final OffsetDateTime dateTime){
        var utcDateTime = dateTime.withOffsetSameInstant(UTC);
        return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
