package modelo;

import java.util.ArrayList;
import java.util.List;

public class Vuelo {
	private int CapacidadPasajeros;
	protected float ConsumoCombustible;
	protected List<Pasajero> Pasajero;
	
public Vuelo(int CapacidadPasajeros, float ConsumoCombustible) {
	
	this.CapacidadPasajeros = CapacidadPasajeros;
	this.ConsumoCombustible = ConsumoCombustible;
	this.Pasajero = new ArrayList<>();
	
}
	public int getCapacidadPasajeros (){
		return CapacidadPasajeros;
}
	public float getConsumoCombustible () {
		return ConsumoCombustible;
}


}