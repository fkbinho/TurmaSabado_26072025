package model;

public interface ControladorMusicaPremium extends ControladorMusica {

	void downloadMusica(int numeroMusica);
	void ouvirOffline();
	void qualidadeAudioAlta();
	void semAnuncios();
}
