package modelo;

public abstract class VueloComercial extends Vuelo {

	public VueloComercial(int CapacidadPasajeros, float ConsumoCombustible) {
		super(CapacidadPasajeros, ConsumoCombustible);
}
	public float CalcularRecaudion() {
		float total = SumaPasaje();
		float TotalConIVA = total * 1.21f;
		return TotalConIVA - getConsumoCombustible();
	}

}
