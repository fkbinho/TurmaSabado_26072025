package principal;

import model.Amazon;
import model.Computador;
import model.ControladorMusicaPremium;
import model.SpotifyPremium;

public class Main02 {

	public static void main(String[] args) {
		
		Computador comp = new Computador();
		
		comp.ligar();
		
		comp.desligar();
		
		ControladorMusicaPremium controlador = new SpotifyPremium();
		
		controlador.tocar();
		controlador.pausar();
		
	}

}
