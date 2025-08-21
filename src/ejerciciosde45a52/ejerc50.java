package ejerciciosde45a52;

import java.util.Scanner;

public class ejerc50 {
	static Scanner scanner = new Scanner (System.in);
	
	
	   public static void main(String[] args) {
		   String palabra;
		   System.out.println("ingrese un numero decimal: ");
		   palabra = scanner.nextLine();
		   try {
			 
			   
		double numero = Double.parseDouble(palabra);
		
		double resultado = obtenerFraccion(numero);
		
		System.out.println("la parte fraccionaria es: " + resultado);
			   
		} catch (Exception e) {
			System.err.println("error debe ingresar un número valido");
		}
		  
	}
	  static private double obtenerFraccion(double numero) {
	 
		  int parteEntera = (int) numero;  
	        double fraccion = numero - parteEntera;
	        return fraccion;
}
	  }
