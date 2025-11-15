package moduloCincoEx10;

import java.util.Scanner;

public class ModuloCincoEx10 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		Produto p = new Produto();

		System.out.print("Digite o nome do produto: ");
		p.nome = entrada.nextLine();

		System.out.print("Digite o preço de custo: ");
		p.precoCusto = entrada.nextDouble();

		System.out.print("Digite o preço de venda: ");
		p.precoVenda = entrada.nextDouble();

		System.out.print("Digite o valor das despesas: ");
		p.despesas = entrada.nextDouble();

		p.calcularMargemLucro();

		System.out.println("\nProduto: " + p.nome);
		System.out.printf("Margem de lucro: %.2f%%\n", p.getMargemLucro());

		entrada.close();
	}

}
