package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Cliente;

public class ClienteDAO {
	public void inserir(Cliente cliente) throws DatabaseException{
		String sql = "INSERT INTO clientes "
				+ "(nome, telefone, email, sexo, data_cadastro) VALUES (?,?,?,?,?)";	
		
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, cliente.getNome());
			stmt.setString(2, cliente.getTelefone());
			stmt.setString(3, cliente.getEmail());
			stmt.setString(4, cliente.getSexo());
			stmt.setString(5, cliente.getDataCadastro());
			
			stmt.execute();
			
			stmt.close();
			conexao.close();
			
		}catch(SQLException e) {
			throw new DatabaseException("SQL: Erro ao inserir cliente na base de dados");
		}
	}
	
	public void excluir(int id) throws DatabaseException{
		String sql = "DELETE FROM clientes WHERE id=?";
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, id);
			stmt.execute();
			
			stmt.close();
			conexao.close();
			
		}catch(SQLException e) {
			throw new DatabaseException("SQL: Erro ao excluir cliente da base de dados");
		}
	}
	
	public ArrayList<Cliente> listar() throws DatabaseException {

	    String sql = "SELECT * FROM clientes";
	    ArrayList<Cliente> clientes = new ArrayList<>();

	    try{
	    	Connection conexao = Conexao.conectar();
	        PreparedStatement stmt = conexao.prepareStatement(sql);
	        ResultSet resultSet = stmt.executeQuery();
	        
	        while (resultSet.next()) {
	            Cliente cliente = new Cliente(
	                resultSet.getInt("id"),
	                resultSet.getString("nome"),
	                resultSet.getString("telefone"),
	                resultSet.getString("email"),
	                resultSet.getString("sexo"),
	                resultSet.getString("data_cadastro")
	            );
	            clientes.add(cliente);
	        }
	        return clientes;
	    } catch(SQLException e){
	    	throw new DatabaseException("SQL: Não foi possivel recuperar os clientes da tabela");
	    }
	}
	
	public void atualizar(Cliente cliente) throws DatabaseException{
		String sql = "UPDATE clientes SET nome=?, "
				+ "telefone=?, email=?, sexo=?, data_cadastro=? WHERE id=?";
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, cliente.getNome());
			stmt.setString(2, cliente.getTelefone());
			stmt.setString(3, cliente.getEmail());
			stmt.setString(4, cliente.getSexo());
			stmt.setString(5, cliente.getDataCadastro());
			stmt.setInt(6, cliente.getId());
			
			stmt.executeUpdate();
			stmt.close();
			conexao.close();
		}catch(SQLException e) {
			throw new DatabaseException("SQL: Erro ao atualizar cliente na base de dados");
		}
	}
	// CONSULTAR CLIENTES POR NOME
	public ArrayList<Cliente> buscaPorNome(String nomebusca) throws DatabaseException{
		ArrayList<Cliente> clientes = new ArrayList<>();
		String sql = "SELECT * FROM clientes WHERE nome LIKE ?";
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, "%" + nomebusca + "%");
			ResultSet resultSet = stmt.executeQuery();
			
			while(resultSet.next()) {
				String nome = resultSet.getString("nome");
				String telefone = resultSet.getString("telefone");
				String email = resultSet.getString("email");
				String sexo = resultSet.getString("sexo");
				String data = resultSet.getString("data_cadastro");
				int id = resultSet.getInt("id");
				
				Cliente cliente = new Cliente(id, nome, telefone, email, sexo, data);
				clientes.add(cliente);
			}
			
			stmt.close();
			conexao.close();
		}catch(SQLException e) {
			throw new DatabaseException("SQL: Erro ao fazer consulta por nome na base de dados");
		}
		return clientes;
	}
	
	public ArrayList<Cliente> buscaPorData(String data1, String data2) throws DatabaseException{
		ArrayList<Cliente> clientes = new ArrayList<>();
		String sql = "SELECT * FROM clientes WHERE date("
				+ " substr(data_cadastro, 7, 4) || '-' ||"
				+ " substr(data_cadastro, 4, 2) || '-' ||"
				+ " substr(data_cadastro, 1, 2))"
				+ " BETWEEN ? AND ? ORDER BY data_cadastro";
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, data1);
			stmt.setString(2, data2);
			ResultSet resultSet = stmt.executeQuery();
			
			while(resultSet.next()) {
				String nome = resultSet.getString("nome");
				String telefone = resultSet.getString("telefone");
				String email = resultSet.getString("email");
				String sexo = resultSet.getString("sexo");
				String data = resultSet.getString("data_cadastro");
				int id = resultSet.getInt("id");
				
				Cliente cliente = new Cliente(id, nome, telefone, email, sexo, data);
				clientes.add(cliente);
			}
			
			stmt.close();
			conexao.close();
		}catch(SQLException e) {
			throw new DatabaseException("SQL: Erro ao fazer consulta por período na base de dados");
		}
		return clientes;
	}

}
