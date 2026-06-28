package util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
// FUNÇÃO AUXILIAR PARA VALIDAÇÃO DE DADOS
public class Validar {
	
	public static boolean validarNome(String texto) {
		String regex = "^[A-Za-zÀ-ÿ ]+$";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(texto);
		
		if(matcher.find())
			return true;
		else return false;
	}

	public static boolean validarEmail(String texto) {
		String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9+_.-]+$";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(texto);
		
		if(matcher.find())
			return true;
		else return false;
	}

	public static boolean validarTelefone(String texto) {
		String regex = "^\\(\\d{2}\\)\\s?\\d{4,5}-\\d{4}$";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(texto);
		
		if(matcher.find())
			return true;
		else return false;
	}
}
