package electrodomesticos.dispositivos;

public abstract class Electrodomestico {
	
	protected boolean estaEncendido;
	protected final int potencia;
	
	public Electrodomestico(int potencia) {
		estaEncendido=false;
		this.potencia=potencia;
	}
	
	public void apagar() {
		estaEncendido=false;
	}
	
	public void encender() {
		estaEncendido=true;
	}
	
	public boolean getEstado() {
		return estaEncendido;
	}
	
	public String toString() {
		String  descripcion=this.getClass().getSimpleName()+"\n";
		descripcion+="Potencia: "+potencia+"\n";
		descripcion+="¿Está encendido? "+estaEncendido;
		return descripcion;
	}

}
