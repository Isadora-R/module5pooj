package moduloCincoEx3;

public class ContaCorrente {

	protected float saldo;
	private String numero;

	public ContaCorrente(String numero, float saldo) {
		this.numero = numero;
		this.saldo = saldo;
	}

	public float getSaldo() {
		return saldo;
	}

	public String getNumero() {
		return numero;
	}

	public boolean sacar(float valor) {
		if (valor <= saldo) {
			saldo -= valor;
			return true;
		}
		return false;
	}

	public void depositar(float valor) {
		saldo += valor;
	}

	public String toString() {
		return "Conta Corrente: " + numero + " | Saldo: R$ " + saldo;
	}
}
