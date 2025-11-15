package moduloCincoEx10;

public class Produto {

	String nome;
	double precoCusto;
	double precoVenda;
	double despesas;
	double margemLucro;

	public void calcularMargemLucro() {
		margemLucro = ((precoVenda - (precoCusto + despesas)) / precoVenda) * 100;
	}

	public double getMargemLucro() {
		return margemLucro;
	}
}
