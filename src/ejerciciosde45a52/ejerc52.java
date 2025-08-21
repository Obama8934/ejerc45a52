package ejerciciosde45a52;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejerc52 {
	static List<String> tareas = new ArrayList<>();
 	
	static Scanner scanner = new Scanner (System.in);
    public static void main(String[] args) throws Exception {
		
    	
    	 
    	 while (true) {
			System.out.println("ingrese la tarea:");
			System.out.println("escribir fin para finalizar");
			String tarea = scanner.nextLine();
			
			if (tarea.isEmpty()) {
				
				throw new Exception("ingrese una tarea y no un vacio");
			}
			else if(tarea.equalsIgnoreCase("fin")) {
				break;
			}
			
			tareas.add(tarea);
			
			
		}
    	 
    	 for (int i = 0; i < tareas.size() - 1; i++) {
 			for (int j = 0; j < tareas.size() - i - 1; j++) {
 				if (tareas.get(j).compareTo(tareas.get(j + 1)) > 0) {
 					
 					String temp = tareas.get(j);
 					tareas.set(j, tareas.get(j + 1));
 					tareas.set(j + 1, temp);

 					

 				}
 			}
 		}

 		// Mostrar la lista ordenada
 		for (int i = 0; i < tareas.size(); i++) {
 			System.out.println(i+1 + "." + tareas.get(i));
 		}
 		
 		
 	}
}
