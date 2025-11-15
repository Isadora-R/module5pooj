package moduloCincoEx9;

public class ModuloCincoEx9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int diaAtual = 12;
		int mesAtual = 11;
		int anoAtual = 2025;

		Pessoa einstein = new Pessoa();
		einstein.ajustaNome("Albert Einstein");
		einstein.ajustaDataDeNascimento(14, 3, 1879);
		einstein.calculaIdade(diaAtual, mesAtual, anoAtual);

		Pessoa newton = new Pessoa();
		newton.ajustaNome("Isaac Newton");
		newton.ajustaDataDeNascimento(4, 1, 1643);
		newton.calculaIdade(diaAtual, mesAtual, anoAtual);

		System.out.println(einstein.informaNome() + " teria " + einstein.informaIdade() + " anos.");

		System.out.println(newton.informaNome() + " teria " + newton.informaIdade() + " anos.");
	}

}
