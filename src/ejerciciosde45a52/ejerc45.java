package ejerciciosde45a52;

import java.util.Scanner;

public class ejerc45 {
	static Scanner scanner = new Scanner (System.in);
		
	
   public static void main(String[] args) {
	   double numero;
	   System.out.println("ingrese un numero decimal: ");
	   numero = scanner.nextFloat();
	   
	  double resultado =  recibirDecimal(numero);
	  
	  System.out.println("el resultadoe es: " + resultado);
}
  static private double recibirDecimal(double numero) {
 
    int numero2 = (int) numero;
    
    double resta = numero - numero2;
    
	return resta;
}
}
