package ejerciciosde45a52;

import java.util.Scanner;

public class ejerc51 {
	static Scanner scanner = new Scanner (System.in);
	
    public static void main(String[] args) {
		
   	 try {
   		System.out.println("ingrese el monto a pagar: ");
      	 double monto = scanner.nextInt();
      	 
      	if (monto <= 0) {
            
            throw new Exception("El monto debe ser mayor que cero");
        }
      	 
      	 double total = evaluarSaldo(monto);
      	 
      	 System.out.println("el total es: " + total);
	} catch (Exception e) {
		System.err.println("error ingrese un dato tipo double");
	}
	}
    
   static private double evaluarSaldo(double monto) {
		
     if (monto >= 15000) {
   	  
   	  double descuento = monto * 0.90;
   	  
		return descuento;
	}
     else if (monto < 15000) {
   	  
		return monto;
	}
	return monto;
}
}
