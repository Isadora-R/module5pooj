package moduloCincoEx05;

public class Vendedor extends Empregado {

	private double valorVendas;
	private double comissao;

	public Vendedor(String nome, String endereco, int idade, int codigoSetor, double salarioBase, double imposto,
			double valorVendas, double comissao) {

		super(nome, endereco, idade, codigoSetor, salarioBase, imposto);
		this.valorVendas = valorVendas;
		this.comissao = comissao;
	}

	public double getValorVendas() {
		return valorVendas;
	}

	public void setValorVendas(double valorVendas) {
		this.valorVendas = valorVendas;
	}

	public double getComissao() {
		return comissao;
	}

	public void setComissao(double comissao) {
		this.comissao = comissao;
	}

	public double calcularSalarioVendedor() {
		double salarioLiquido = super.calcularSalario();
		double valorComissao = valorVendas * comissao;
		return salarioLiquido + valorComissao;
	}

	public String toString() {
		return super.toString() + "\nValor de Vendas: R$ " + valorVendas + " | Comissão: " + (comissao * 100) + "%"
				+ " | Salário Final: R$ " + calcularSalarioVendedor();
	}
}
