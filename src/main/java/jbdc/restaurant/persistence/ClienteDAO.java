package jbdc.restaurant.persistence;

import jbdc.restaurant.persistence.entity.Cliente;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void insert(final Cliente cliente){
        String sql = "INSERT INTO cliente(cpf, nome, telefone, email) VALUES(?, ?, ?, ?)";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement =  connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, cliente.getCpf());
            preparedStatement.setString(2, cliente.getNome());
            preparedStatement.setString(3, cliente.getTelefone());
            preparedStatement.setString(4, cliente.getEmail());

            preparedStatement.executeUpdate();

            System.out.printf("Foram afetados %s registros na base de dados", preparedStatement.getUpdateCount());

        }catch(SQLException ex){
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public void update(final Cliente cliente){
        String sql = "UPDATE cliente SET nome = ?, telefone = ?, email = ? WHERE cpf = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement =  connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, cliente.getNome());
            preparedStatement.setString(2, cliente.getTelefone());
            preparedStatement.setString(3, cliente.getEmail());

            preparedStatement.executeUpdate(sql);

            System.out.printf("Foram afetados %s registros na base de dados", preparedStatement.getUpdateCount());

        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
    }

    public void delete(final String cpf){
        String sql = "DELETE FROM cliente WHERE cpf = ?";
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

    public List<Cliente> findAll(){
        String sql = "SELECT * FROM cliente";
        List<Cliente> clientes = new ArrayList<>();
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement =  connection.prepareStatement(sql)
        ){
            preparedStatement.executeQuery();
            var resultSet = preparedStatement.getResultSet();
            while(resultSet.next()){
                var cliente = new Cliente();
                cliente.setNome(resultSet.getString("nome"));
                cliente.setTelefone(resultSet.getString("telefone"));
                cliente.setEmail(resultSet.getString("email"));
                clientes.add(cliente);
            }

        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
        return clientes;
    }

    public Cliente findByCpf(final String cpf){
        Cliente cliente = new Cliente();
        String sql = "SELECT * FROM employees WHERE cpf = ?";
        try(
                var connection = ConnectionUtil.getConnection();
                var preparedStatement = connection.prepareStatement(sql);
        ){
            preparedStatement.executeQuery();
            var resultSet = preparedStatement.getResultSet();
            if(resultSet.next()){
                cliente.setNome(resultSet.getString("nome"));
                cliente.setTelefone(resultSet.getString("telefone"));
                cliente.setEmail(resultSet.getString("email"));
            }
        }catch(SQLException ex) {
            System.err.println("Erro ao acessar o banco: " + ex.getMessage());
        }
        return cliente;
    }

}