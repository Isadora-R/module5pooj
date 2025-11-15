package moduloCincoEx9;

public class Pessoa {

	private String nome;
	private int dia;
	private int mes;
	private int ano;
	private int idade;

	public void ajustaDataDeNascimento(int dia, int mes, int ano) {
		this.dia = dia;
		this.mes = mes;
		this.ano = ano;
	}

	public void ajustaNome(String nome) {
		this.nome = nome;
	}

	public String informaNome() {
		return this.nome;
	}

	public void calculaIdade(int diaAtual, int mesAtual, int anoAtual) {

		int idadeCalculada = anoAtual - ano;

		if (mesAtual < mes || (mesAtual == mes && diaAtual < mes)) {
			idadeCalculada--;
		}

		this.idade = idadeCalculada;
	}

	public int informaIdade() {
		return this.idade;
	}
}
