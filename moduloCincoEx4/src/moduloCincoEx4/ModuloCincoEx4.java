package moduloCincoEx4;

public class ModuloCincoEx4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Forma f1 = new Circulo(2);
		Forma f2 = new Quadrado(3);
		Forma f3 = new Retangulo(4, 6);
		Forma f4 = new Triangulo(6, 7);

		f1.imprimirNome();
		System.out.println("Área: " + f1.calcularArea() + "\n");

		f2.imprimirNome();
		System.out.println("Área: " + f2.calcularArea() + "\n");

		f3.imprimirNome();
		System.out.println("Área: " + f3.calcularArea() + "\n");

		f4.imprimirNome();
		System.out.println("Área: " + f4.calcularArea());

	}

}
