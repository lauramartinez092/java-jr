package dia2;

import java.io.IOException;
import java.util.Scanner;

public class Menu {
	
	
	
	public static void main(String[] args) throws IOException {
		int opcion;
		ProcessBuilder comandos = new ProcessBuilder();
		Scanner sc= new Scanner(System.in); 
		
		do {
			System.out.println("Bienvenido al sistema");
			System.out.println("1. Calculadora");
			System.out.println("2. Abrir Internet");
			System.out.println("3. Apagar computadora");
			System.out.println("0. Salir");
			opcion = sc.nextInt();
			
			
			switch(opcion) {
			    case 1:
					System.out.println("Abriendo la calculadora");
					comandos.command("calc");
					comandos.start();
					break;
				case 2:
					System.out.println("Abiendo Geogle");
					comandos.command("chrome");
					comandos.start();
					break;
				case 3:
						System.out.println("Apagando en 10 minutos");
						comandos.command("Shutdown -s -t 600");
						comandos.start();
						break;
				case 0:
					System.out.println("Hasta luego ;)");
					break;
				default:
					System.out.println("Opcion inválida");
			}
		}while (opcion !=0);
		sc.close();
	}
					
					
					
}
			

