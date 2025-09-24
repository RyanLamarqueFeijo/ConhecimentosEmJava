package fundamentos;

public class NotaçãoPonto {
	public static void main(String[] args) {
		
		
		String C = "bom dia X";
		
		// Esse comando altera o valor de uma parte, no caso "X"
		/*
		 *É necessário também que afirme através do sinal de igualdade 
		 *qual variavél receberá o método ponto"." replace
		 */
		C = C.replace("X", "Senhora");
		/*
		 * É necessário colocar C = C para o metódo de 
		 * notação ponto .toUpperCase ();
		 */
		// Torna as letras da variável maiúscula
		C = C.toUpperCase ();
		
		// utilizamos isso para concatenar com a sentença anterior:
		C = C.concat("!!!");
		System.out.println(C);
		
		String X = "Ryan"
				.toUpperCase();
		System.out.println(X);
		
		String y = "Bom Dia X"
				.replace("X", "Gui")
				.toUpperCase()
				.concat("!!!");
				System.out.println(y);
				
			int a = 3;
					System.out.println(a);
					//Não é possível colcar notação ponto (.) em tipos primitivos
				
		
		
		
		
		
	}

}
