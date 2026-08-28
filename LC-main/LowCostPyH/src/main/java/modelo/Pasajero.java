package modelo;

public class Pasajero {
	private int MinEsperando;
	private boolean Comprometido;
	private float PrecioPasaje;

public Pasajero(int MinEsperando, boolean Comprometido, float PrecioPasaje) {
	
	this.MinEsperando = MinEsperando; 
	this.Comprometido = Comprometido;
	this.PrecioPasaje =PrecioPasaje;
}

	public int getMinEsperando() {
	return MinEsperando;
	
}

	public boolean Comprometido() {
	return Comprometido;
	
}

	public float PrecioPasaje() {
	return PrecioPasaje;
	
}

}