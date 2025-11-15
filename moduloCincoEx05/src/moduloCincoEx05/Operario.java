package moduloCincoEx05;

public class Operario extends Empregado {

	private double valorProducao;
	private double comissao;

	public Operario(String nome, String endereco, int idade, int codigoSetor, double salarioBase, double imposto,
			double valorProducao, double comissao) {

		super(nome, endereco, idade, codigoSetor, salarioBase, imposto);

		this.valorProducao = valorProducao;
		this.comissao = comissao;
	}

	public double getValorProducao() {
		return valorProducao;
	}

	public void setValorProducao(double valorProducao) {
		this.valorProducao = valorProducao;
	}

	public double getComissao() {
		return comissao;
	}

	public void setComissao(double comissao) {
		this.comissao = comissao;
	}

	public double calcularSalarioOperario() {
		double salarioBaseLiquido = super.calcularSalario();
		double valorComissao = valorProducao * comissao;
		return salarioBaseLiquido + valorComissao;
	}

	public String toString() {
		return super.toString() + " \nValor Produção: R$ " + valorProducao + "| Comissão: " + (comissao * 100) + "%"
				+ " | Salário Final: R$ " + calcularSalarioOperario();
	}
}
