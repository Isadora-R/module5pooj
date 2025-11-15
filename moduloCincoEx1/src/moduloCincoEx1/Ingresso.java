package moduloCincoEx1;

public class Ingresso {
	
	protected double valor;
	private boolean vendido;
	
	public Ingresso(double valor) {
		this.valor = valor;
		this.vendido = false;
	}
	
	public double getValor() {
		return valor;
	}
	
	public boolean foiVendido() {
		return vendido;
	}
	
	public void vender() {
		this.vendido = true;
	}
	
	public String toString() {
		return "Ingresso - Valor: R$ " + valor + (vendido? " (Vendido)" : "(Disponível");
	}

}
