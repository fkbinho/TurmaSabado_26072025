package model;

public class Spotify implements ControladorMusica {

	@Override
	public void tocar() {
		System.out.println("Tocando música no Spotify");	
	}

	@Override
	public void pausar() {
		System.out.println("Música pausada no Spotify");
	}

	@Override
	public void parar() {
		System.out.println("Música parada no Spotify");
	}

	@Override
	public void avancar() {
		System.out.println("Avançando para a próxima música no Spotify");
	}

	@Override
	public void voltar() {
		System.out.println("Voltando para a música anterior no Spotify");
	}

	@Override
	public void selecionarMusica(int numeroMusica) {
		System.out.println("Selecionando a música número " + numeroMusica + " no Spotify");
	}

	@Override
	public void selecionarPlaylist(int numeroPlaylist) {
		System.out.println("Selecionando a playlist número " + numeroPlaylist + " no Spotify");
	}
	
}
