package fundamentos;

public class TiposPrimitivos {
	public static void main(String[] args) {
		//informações do funcionário

		// Tipos numéricos inteiros
		byte anosdeEmpresa = 127;
		short numerodeVoos = 32767;
		int id = 56789;
		long PontosAcumulados = 3_234_845_223L;

		// Tipos numéricos reais
		float salario = 11_445.44F;
		double vendasAcumuladas = 2_991_797_103.01;

		// Tipo Booleano
		boolean estaDeFerias = false; // true

		// Tipo Caractere
		char status = 'A'; // ativo

		// Dias de empresa
		System.out.println(anosdeEmpresa * 365);

		// Número de viagens
		System.out.println(numerodeVoos / 2);
		
		// Pontos por real
		System.out.println(PontosAcumulados / vendasAcumuladas);

		//funcionário com essa ID ganha quanto
		System.out.println(id + ": ganha -> " + salario);

		//funcionario está de férias ?
		System.out.println("Férias " + estaDeFerias);

		//mostre seu status
		System.out.println("Status: " + status);
	}

}
