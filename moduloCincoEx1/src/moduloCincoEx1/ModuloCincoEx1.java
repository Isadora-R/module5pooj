package moduloCincoEx1;

public class ModuloCincoEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Evento evento = new Evento();

		evento.adicionarIngresso(new Ingresso(50));
		evento.adicionarIngresso(new IngressoVIP(50, 30));
		evento.adicionarIngresso(new Ingresso(60));
		
		System.out.println("\nTodos os ingressos");
		evento.listarTodos();

		evento.venderIngresso(0); 
		evento.venderIngresso(1);
		
		
		System.out.println("\nDepois dass vendas");
		evento.listarTodos();

		System.out.println("\nIngressos disponíveis");
		evento.mostrarIngressosNaoVendidos();

		System.out.println("\nTotal");
		System.out.println("R$ " + evento.calcularTotalVendido());

	}

}
