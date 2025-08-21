package ejerciciosde45a52;

import java.util.Scanner;

public class ejerc47 {
	static Scanner scanner = new Scanner (System.in);
	
     public static void main(String[] args) {
		
    	 System.out.println("ingrese el monto a pagar: ");
    	 double saldo = scanner.nextInt();
    	 
    	 double total = evaluarSaldo(saldo);
    	 
    	 System.out.println("el total es: " + total);
	}
     
    static private double evaluarSaldo(double saldo) {
		
      if (saldo >= 15000) {
    	  
    	  double descuento = saldo * 0.90;
    	  
		return descuento;
	}
      else if (saldo < 15000) {
    	  
		return saldo;
	}
	return saldo;
	}
}
