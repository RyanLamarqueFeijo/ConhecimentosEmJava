package fundamentos;

public class TipoString {
	public static void main(String[] args) {
		
		/*
		 * String é o conjunto de caracteres com tratamentos
		 * especiais
		 */
		
		/*
		 * Utilizamos ".chart()" para dizer na saída qual a posição
		 * do caractere no valor mencionado antes dos paretenses indicado na
		 * notaçao ponto.
		 */
		System.out.println("olá pessoal".charAt(2));
		
		
		String s = "Boa tarde";
		s = s.toUpperCase();
		System.out.println(s.concat("!!!"));
		System.out.println(s + "!!!");
		System.out.println(s.startsWith("boa"));
		
	}

}
