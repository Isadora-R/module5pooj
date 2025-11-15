package moduloCincoEx3;

public class ContaEspecial extends ContaCorrente {

	private float limite;

	public ContaEspecial(String numero, float saldo, float limite) {
		super(numero, saldo);
		this.limite = limite;
	}

	public boolean sacar(float valor) {

		if (valor <= saldo + limite) {
			saldo -= valor;
			return true;
		}

		return false;
	}

	public String toString() {
		return "Conta Especial: " + getNumero() + " | Saldo: R$ " + saldo + " | Limite: R$ " + limite;
	}
}
