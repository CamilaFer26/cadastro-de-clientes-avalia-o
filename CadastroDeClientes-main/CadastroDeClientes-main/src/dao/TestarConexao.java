package dao;

import java.sql.Connection;

public class TestarConexao {

	public static void main(String[] args) {
		
		Connection conexao;
		try {
			conexao = Conexao.conectar();
			System.out.println("Conectado com sucesso!");
		} catch (DatabaseException e) {
			System.out.println("Erro ao se conectar ao banco");
			e.printStackTrace();
		}	
	}
}
