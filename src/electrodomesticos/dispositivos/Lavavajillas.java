package electrodomesticos.dispositivos;

public final class Lavavajillas extends Electrodomestico implements Programable {

	private int programa;
	private int horaEncendido;

	public Lavavajillas(int potencia) {
		super(potencia);
	}
	
	public void setPrograma(int programa) {
		this.programa=programa;
	}

	public void programar(int horaEncendido) {
		this.horaEncendido=horaEncendido;		
	}
	
	public String toString() {
		String descripcion=super.toString()+"\n";
		descripcion+="Programa seleccionado: "+programa+"\n";
		descripcion+="Hora de encendido: "+horaEncendido;
		return descripcion;
	}
}
