package moduloCincoEx1;

public class IngressoVIP extends Ingresso {

	private double valorAdicional;

	public IngressoVIP(double valor, double valorAdicional) {
		super(valor);
		// TODO Auto-generated constructor stub
		this.valorAdicional = valorAdicional;
	}

	public double getValor() {
		return super.getValor() + valorAdicional;
	}

	public String toString() {
		return "Ingresso VIP - Valor: R$ " + getValor() + " (Adicional: R$ " + valorAdicional + ")"
				+ (foiVendido() ? " (Vendido)" : " (Disponível)");
	}

}
