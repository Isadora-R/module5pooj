package moduloCincoEx1;
import java.util.ArrayList;
import java.util.List;

public class Evento {

	private List<Ingresso> ingressos;

	public Evento() {
		this.ingressos = new ArrayList<>();
	}

	public void adicionarIngresso(Ingresso ingresso) {
		ingressos.add(ingresso);
	}

	public boolean venderIngresso(int indice) {
		if (indice < 0 || indice >= ingressos.size()) {
			return false;
		}
		Ingresso ing = ingressos.get(indice);
		if (!ing.foiVendido()) {
			ing.vender();
			return true;
		}
		return false;
	}

	public double calcularTotalVendido() {
		double total = 0;
		for (Ingresso ing : ingressos) {
			if (ing.foiVendido()) {
				total += ing.getValor();
			}
		}
		return total;
	}

	public void mostrarIngressosNaoVendidos() {
		System.out.println("Ingressos NÃO vendidos:");
		for (Ingresso ing : ingressos) {
			if (!ing.foiVendido()) {
				System.out.println(ing);
			}
		}
	}

	public void listarTodos() {
		System.out.println("Lista de todos os ingressos:");
		for (Ingresso ing : ingressos) {
			System.out.println(ing);
		}
	}
}
