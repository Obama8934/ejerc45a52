package ejerciciosde45a52;

import java.util.Iterator;
import java.util.Scanner;

public class ejerc49 {
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("cuantas temperaturas va a ingresar:");
		int cantidad = scanner.nextInt();

		double[] temperaturas = new double[cantidad];

		for (int i = 0; i < temperaturas.length; i++) {

			System.err.println("ingrese las temperaturas: ");
			temperaturas[i] = scanner.nextDouble();
		}

		double[] mostrar = recibirTemperaturas(temperaturas);

		System.err.println("temperaturas mayores a 30");
			for (int j = 0; j < mostrar.length; j++) {
                 
				
				System.out.println(mostrar[j]);
			}
		}
	

	static private double[] recibirTemperaturas(double[] temperaturas) {
		int contador = 0;

		for (int i = 0; i < temperaturas.length; i++) {
			if (temperaturas[i] > 30) {

				contador++;
			}
		}
		double[] temperaturas2 = new double[contador];

		int k = 0;
		for (int i = 0; i < temperaturas.length; i++) {

			if (temperaturas[i] > 30) {

				
					temperaturas2[k] = temperaturas[i];
					 k++;
			}
		}
		return temperaturas2;
	}
}
