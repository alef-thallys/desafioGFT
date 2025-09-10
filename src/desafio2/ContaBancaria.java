package desafio2;

public class ContaBancaria {
	private long saldo;
	
	public void depositar(long deposito) {
		if (deposito <= 0) {
			throw new IllegalArgumentException("Valor de deposito deve ser maior que 0.");
		}
		saldo += deposito;
		System.out.println("Deposito concluido! Novo saldo: " + saldo);
	}
	
	public void sacar(long saque) {
		if (saque <= 0) {
			throw new IllegalArgumentException("Saque inválido! O valor deve ser maior que 0.");
		}
		
		if (saque > saldo) {
			throw new IllegalArgumentException("Saldo insuficiente! Saque maior que o saldo disponível.");
		}
		
		saldo -= saque;
		System.out.println("Saque concluído! Novo saldo: " + saldo);
	}
	
	public long getSaldo() {
		return saldo;
	}
}
