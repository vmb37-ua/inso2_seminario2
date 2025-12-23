package es.usal.inso2.view;

import java.util.Scanner;

import es.usal.inso2.controller.ControladorUsuario;
import es.usal.inso2.model.Usuario;

public class App {

	public static void main(String[] args) {

		ControladorUsuario cliente = new ControladorUsuario();

		int opcion;
		
		Scanner scanIn = new Scanner(System.in);
		
		do {
			System.out.println("------------MENU---------------");
			System.out.println("1. Añadir usuario");
			System.out.println("2. Consultar usuario");
			System.out.println("3. Salir");
			System.out.println("-------------------------------");
			System.out.print("? ");
			
			opcion = scanIn.nextInt();
			if (opcion == 1) {
				System.out.print("Introduce nombre: ");
				String nombre = scanIn.next();
				System.out.print("Introduce apellido1: ");
				String ape1 = scanIn.next();
				System.out.print("Introduce apellido2: ");
				String ape2 = scanIn.next();
				System.out.println();
				int id = cliente.insertarUsuario(nombre, ape1, ape2);
				System.out.println("El usuario añadido tiene el código " + id);
			}
			else if (opcion == 2) {
				System.out.print("Introduce identificador: ");
				int id = scanIn.nextInt();
				Usuario u = cliente.obtenerUsuario(id);
				if (u.getIdentificador() == -1) {
					System.out.println("ERROR AL OBTENER USUARIO");
				}
				else {
					System.out.println("El usuario es: [" + u.getIdentificador() + "] " + u.getApe1() + " " + u.getApe2() + ", " + u.getNombre());
				}
			}
		} while (opcion != 3);
		
		scanIn.close();
		
		System.out.println("ADIÓS");
	}

}
