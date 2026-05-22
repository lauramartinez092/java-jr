package dia10;

import java.util.Random;
import java.util.Scanner;

public class Aprende {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		int aciertos = 0;
		int errores = 0;
		
		System.out.println("¡Bienvenido al juego de multiplicar");
		System.out.println("Debes resolver la multiplicacion. Ingresa 0 para salir.");
		
		while (true) {
			int numero1 = random.nextInt(9) + 1; // Numero 1 y 9
			int numero2 = random.nextInt(9) + 1; // Numero 1 y 9
			int resultadoCorrecto = numero1 =numero2;
			
			System.out.println("¿Cuanto es " + numero1 + " x " + numero2 + "?");
			int respuestaUsuario = scanner.nextInt();
			
			if (respuestaUsuario == 0) {
				break; // Salir del juego
			}
			
			if (respuestaUsuario == resultadoCorrecto) {
				System.out.println("¡Correcto! Bien hecho.");
				aciertos++;
			}else {
					System.out.println("Incorrecto. La respuesta correcta era" + resultadoCorrecto + ".");
					errores++;
				}
				
				
				}
			
			System.out.println("/nJuego terminado.");
			System.out.println("Aciertos: " + aciertos);
			System.out.println("Errores: " + errores);
			
			scanner.close();
			
			
			}
			
		}
		
		
	


