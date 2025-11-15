package moduloCincoEx8;

public class ControleRemoto {

	private boolean ligada;
	private int volume;
	private int canal;
	private boolean mute;
	private int volumeAnterior;

	public ControleRemoto() {
		this.ligada = false;
		this.volume = 1;
		this.canal = 1;
		this.volumeAnterior = this.volume;
		this.mute = false;
	}

	public void ligarDesligar() {
		this.ligada = !this.ligada;

		if (!ligada) {
			System.out.println("TV desligada.");
		} else {
			System.out.println("TV ligada.");
		}
	}

	public void aumentarVolume() {
		if (ligada && volume < 100) {
			if (mute)
				desativarMute();
			volume++;
		}
	}

	public void diminuirVolume() {
		if (ligada && volume > 0) {
			if (mute)
				desativarMute();
			volume--;
		}
	}

	public void aumentarCanal() {
		if (ligada) {
			canal++;
		}
	}

	public void diminuirCanal() {
		if (ligada && canal > 1) {
			canal--;
		}
	}

	public void mudarCanal(int novoCanal) {
		if (ligada && novoCanal > 0) {
			this.canal = novoCanal;
		}
	}

	public int getVolume() {
		return volume;
	}

	public int getCanal() {
		return canal;
	}

	public void ativarMute() {
		if (ligada && !mute) {
			mute = true;
			volumeAnterior = volume;
			volume = 0;
		}
	}

	public void desativarMute() {
		if (ligada && mute) {
			mute = false;
			volume = volumeAnterior;
		}
	}

}
