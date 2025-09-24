

package projetos;

public class ConversorDeTemperatura { 
	/**
	 * @author lamar
	 * @param args
	 * Equação utilizada para a achar o valor em celsius de uma temperatura
	 * medida em fahrenheit: (farenheit - 32) * 5 / 9 = celsius
	 */
	public static void main(String[] args) {
		
		/*Aqui determinamos um valor literal para a variável 
		 Fahrenheit (unidade de medida, ao qual queremos converter para a celsius*/
		double fahrenheit = 86;
		
		//Aqui definimos o valor a ser subtraido do minuendo.
		final double subtraendo = 32;
		
		//Numero pelo qual o resultado obtido será multiplicado.
		final double fator = 5;
		
		//Numero pelo qual o produto será dividido 
		final double divisor = 9;

		/*Aqui afirmamos a lógica para obter o valor de celsius 
		 *sendo: (farenheit - 32) * 5 / 9 = celsius*/
		double celsius = (fahrenheit - subtraendo) * fator / divisor;

		//Aqui indicamos para o sistema que mostre o valor da variável celsius
		System.out.println("Aqui está seu resultado em Celsius: " + celsius + "c");

		  

		fahrenheit = 100;

		celsius = (fahrenheit - subtraendo) * fator / divisor;

		System.out.println("Aqui está seu resultado em Celsius: " + celsius + "c");

	}

}
