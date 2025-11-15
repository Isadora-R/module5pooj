package moduloCincoEx3;

public class ModuloCincoEx3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ContaCorrente conta1 = new ContaCorrente("123", 500);
		ContaEspecial conta2 = new ContaEspecial("456", 300, 200);

		System.out.println(conta1);
		System.out.println(conta2);

		System.out.println("\n Sacando na Conta Corrente R$ 600");
		if (conta1.sacar(600)) {
			System.out.println("Saque realizado!!!!");
		} else {
			System.out.println("Saque negado.");
		}
		System.out.println(conta1);

		System.out.println("\nSaque na Conta Especial");
		if (conta2.sacar(450)) {
			System.out.println("Saque realizado!!!");
		} else {
			System.out.println("Saque negado.");
		}
		System.out.println(conta2);

	}

}
