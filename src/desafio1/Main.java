package desafio1;

public class Main {
	public static void main(String[] args) {
		var contato1 = new Contato();
		var contato2 = new Contato();
		
		contato1.setNome(null);
		contato1.setTelefone(null);
		
		contato2.setNome("Maria");
		contato2.setTelefone("1212121212");
		
		System.out.println(contato1.exibir());
		System.out.println(contato2.exibir());
	}
}
