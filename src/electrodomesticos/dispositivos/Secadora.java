package electrodomesticos.dispositivos;

public final class Secadora extends Electrodomestico implements Programable {

	private boolean depositoLleno;
	private int horaEncendido;
	
	public Secadora(int potencia) {
		super(potencia);
		depositoLleno=false;
	}

	public void programar(int horaEncendido) {
		this.horaEncendido=horaEncendido;		
	}
	
	public void vaciarDeposito() {
		this.depositoLleno=false;
	}
	
	public String toString() {
		String descripcion=super.toString()+"\n";
		descripcion+="¿Depósito lleno? "+depositoLleno+"\n";
		descripcion+="Hora de encendido: "+horaEncendido;
		return descripcion;
	}

}
