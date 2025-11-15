package moduloCincoEx8;

public class ModuloCincoEx8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ControleRemoto cr = new ControleRemoto();

		cr.ligarDesligar();

		System.out.println("Canal atual: " + cr.getCanal());
		System.out.println("Volume atual: " + cr.getVolume());

		cr.aumentarVolume();
		cr.aumentarVolume();
		System.out.println("Volume depois de aumentar: " + cr.getVolume());

		cr.ativarMute();
		System.out.println("Volume depois do MUTE: " + cr.getVolume());

		cr.desativarMute();
		System.out.println("Volume depois de desativar MUTE: " + cr.getVolume());

		cr.aumentarCanal();
		System.out.println("Canal atual: " + cr.getCanal());

		cr.mudarCanal(45);
		System.out.println("Canal depois de trocar: " + cr.getCanal());

		cr.ligarDesligar();

	}

}
