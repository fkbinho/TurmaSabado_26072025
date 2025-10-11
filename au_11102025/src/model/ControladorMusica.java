package model;

public interface ControladorMusica {

	void tocar();
	void pausar();
	void parar();
	void avancar();
	void voltar();
	void selecionarMusica(int numeroMusica);
	void selecionarPlaylist(int numeroPlaylist);
}
