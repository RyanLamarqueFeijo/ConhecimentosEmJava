package fundamentos;

public class Inferencia {
	
	public static void main(String[] args) {
		
		/*
		 * com o comando "var"
		 * não se pode mudar o tipo de calor atribuído a
		 * variável. Isso é:
		 * Se o valor for numérico não poderá ser textual e vice versa.
		 */
		var a = "salmonela";

		System.out.println(a);

		var b = 777;

		System.out.println(b);
	}

}
