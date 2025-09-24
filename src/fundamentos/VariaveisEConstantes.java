package fundamentos;

public class VariaveisEConstantes {
	public static void main(String[] args) {
		
		/*Abaixo damos valor as variáveis chamadas
		sendo: 3.4 para raio e, 3.14159 para pi*/
		double raio = 3.4;
		final double pi = 3.14159;

		/*aqui dizemos que a variável area é
		igual a pi vezes o raio ao quadrado*/
		double area = pi * raio * raio;

		/*aqui dizemos para o sistema mostrar
		na saída a variável "area"*/
	System.out.println(area); //saida 01

		/*também podemos imputar ao sistema
		outro cálculo em conjunto.*/
		raio = 10;

		area = pi * raio *raio;

	System.out.println(area);//saida 02

	}
}
