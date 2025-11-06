package electrodomesticos.dispositivos;

public final class Lavadora extends Electrodomestico {

	private final int maximoRevoluciones;
	
	public Lavadora(int potencia, int maximoRevoluciones) {
		super(potencia);
		this.maximoRevoluciones=maximoRevoluciones;
	}

}
