package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	
	private static String url = "jdbc:sqlite:C:\\Users\\camil\\eclipse-workspace\\CadastroDeClientes-main\\CadastroDeClientes-main\\src\\dao\\clientes.db";
	
	public static Connection conectar() throws DatabaseException{
		Connection conexao = null;
		try {
			conexao = DriverManager.getConnection(url);
			return conexao;	
		} catch (SQLException e) {
			throw new DatabaseException("SQL: Não foi possivel se conectar à base de dados");
		}		
	}

}
