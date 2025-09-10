package desafio1;

public class Contato {
	private String nome;
	private String telefone;
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome inválido. Tente novamente!");
		}
		
		this.nome = nome;
	}
	
	public String getTelefone() {
		return telefone;
	}
	
	public void setTelefone(String telefone) {
		if (telefone == null || telefone.isBlank()) {
			throw new IllegalArgumentException("Telefone inválido. Tente novamente!");
		}
		
		this.telefone = telefone;
	}
	
	public String exibir() {
		return "Nome: " + nome + ", Telefone: " + telefone;
	}
}
