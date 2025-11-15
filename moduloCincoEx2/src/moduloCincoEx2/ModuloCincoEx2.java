package moduloCincoEx2;

public class ModuloCincoEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Empregado e1 = new Empregado("João", 2500f);
		Gerente g1 = new Gerente("Maria", 5000f, "TI");
		Vendedor v1 = new Vendedor("Carlos", 2000f, 0.15f); // 15%

		System.out.println("Empregado::");
		System.out.println(e1);

		System.out.println("\nGerente:");
		System.out.println(g1);

		System.out.println("\nVendedor:");
		System.out.println(v1);

	}

}
