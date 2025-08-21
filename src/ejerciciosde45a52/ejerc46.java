package ejerciciosde45a52;

import java.util.Scanner;

public class ejerc46 {
	static Scanner scanner = new Scanner (System.in);
	
    public static void main(String[] args) {
		
    	System.out.println("ingrese una palabra: ");
    	String palabra = scanner.next();
    	
    	int contador = contarVocales(palabra);
    	
    	System.out.println("las veces fueron: " + contador);
	}
    
    static private int contarVocales(String palabra) {
		int contador =0;
        for (int i = 0; i < palabra.length(); i++) {
        	
        	char c = palabra.charAt(i);
        	
        	if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
        		    c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
				
        		contador++;
			}
			
		}
        return contador;
	}
}
