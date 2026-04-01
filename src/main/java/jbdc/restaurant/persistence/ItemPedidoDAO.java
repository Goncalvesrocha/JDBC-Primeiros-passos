package jbdc.restaurant.persistence;

import jbdc.restaurant.persistence.entity.ItemPedido;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ItemPedidoDAO {
    public void insert(final ItemPedido item){
        String sql = "INSERT INTO itempedido(item, valorUnitario, quantidade, id_pedido) VALUES(?, ?, ?, ?)";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, item.getItem());
            preparedStatement.setString(2, String.valueOf(item.getValorUnitario()));
            preparedStatement.setString(3, String.valueOf(item.getQuantidade()));
            preparedStatement.setString(4, String.valueOf(item.getId_pedido()));

            preparedStatement.executeUpdate();

            System.out.printf("Foram afetados %s registros na base de dados", preparedStatement.getUpdateCount());

        }catch(SQLException ex){
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public void update(final ItemPedido item){
        String sql = "UPDATE itempedido SET item = ?, valorUnitario = ?, quantidade = ?, id_pedido = ? WHERE id = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, item.getItem());
            preparedStatement.setString(2, String.valueOf(item.getValorUnitario()));
            preparedStatement.setString(3, String.valueOf(item.getQuantidade()));
            preparedStatement.setString(4, String.valueOf(item.getId_pedido()));
            preparedStatement.setString(5, String.valueOf(item.getId()));

            preparedStatement.executeUpdate();

            System.out.printf("Foram afetados %s registros na base de dados", preparedStatement.getUpdateCount());

        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public void delete(final Long id){
        String sql = "DELETE FROM itempedido WHERE id = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, String.valueOf(id));

            preparedStatement.executeUpdate();

            System.out.printf("Foram afetados %s registros na base de dados", preparedStatement.getUpdateCount());
        }catch(SQLException ex){
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public List<ItemPedido> findAll(){
        String sql = "SELECT * FROM itempedido";
        List<ItemPedido> itens = new ArrayList<>();
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement = connection.prepareStatement(sql)
        ){
            preparedStatement.executeQuery();
            var resultSet = preparedStatement.getResultSet();

            while(resultSet.next()){
                var item = new ItemPedido();
                item.setId(resultSet.getLong("id"));
                item.setItem(resultSet.getString("item"));
                item.setValorUnitario(resultSet.getBigDecimal("valorUnitario"));
                item.setQuantidade(resultSet.getInt("quantidade"));
                item.setId_pedido(resultSet.getLong("id_pedido"));
                itens.add(item);
            }

        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
        return itens;
    }

    public ItemPedido findById(final Long id){
        ItemPedido item = new ItemPedido();
        String sql = "SELECT * FROM itempedido WHERE id = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement = connection.prepareStatement(sql);
        ){
            preparedStatement.setString(1, String.valueOf(id));

            preparedStatement.executeQuery();
            var resultSet = preparedStatement.getResultSet();

            if(resultSet.next()){
                item.setId(resultSet.getLong("id"));
                item.setItem(resultSet.getString("item"));
                item.setValorUnitario(resultSet.getBigDecimal("valorUnitario"));
                item.setQuantidade(resultSet.getInt("quantidade"));
                item.setId_pedido(resultSet.getLong("id_pedido"));
            }
        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
        return item;
    }
}
