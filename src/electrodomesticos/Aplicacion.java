package electrodomesticos;

import electrodomesticos.dispositivos.*;

public class Aplicacion {

	public Aplicacion() {
		Programable unElectrodomesticoProgramable = new Secadora(200);
		System.out.println(unElectrodomesticoProgramable);
		unElectrodomesticoProgramable = new Lavavajillas(200);
		System.out.println(unElectrodomesticoProgramable);

		// La siguiente línea da error: una lavadora no es programable.
		// unElectrodomesticoProgramable=new Lavadora(200,2000);

		Electrodomestico unElectrodomestico = new Lavadora(299, 2000);
		System.out.println(unElectrodomestico);

		// No puedo programar la secadora porque, en el momento en el que
		// escribo el programa, no sé si unElectrodomestico es programable
		// o no.
		// unElectrodomestico.programar(20);

	}

	public static void main(String[] args) {
		Aplicacion app = new Aplicacion();
	}

}
