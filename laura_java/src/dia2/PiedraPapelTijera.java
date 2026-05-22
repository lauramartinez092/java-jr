package dia2;

import java.util.Random;
import java.util.Scanner;

public class PiedraPapelTijera { 
	
	
	
	public static void main(String[] args) {
		int aleatorio, opcion;
		Scanner sc = new Scanner (System.in);
		Random rand = new Random();
		
		do {
			//piedra 1, papel 2, tijera 3
			System.out.println("Elige: ");
			System.out.println("1. Piedra/n2.Papel1/n3.Tijera/no. Salir/nOpcion: ");
			opcion = sc.nextInt();
			aleatorio = rand.nextInt(1,4);
			switch (opcion) {
			case 1:
				System.out.println("Elegiste PIEDRA");
				break;
			case 2:
				System.out.println("Elegiste PAPEL");
				break;
			case 3:
				System.out.println("Elegiste TIJERA");
				break;
				default:
					System.out.println("Veo que quieres jugar :(");
			}
			
			switch(aleatorio) {
			case 1:
				System.out.println("Yo elegi PIEDRA");
				break;
				case 2:
					System.out.println("Yo elegi PAPEL");
				break;
			case 3:
				System.out.println("Yo elegi TIJERA");
				break;
				default:
					System.out.println("No se que me pasa :(");
			}
			
			if (opcion == 2 && aleatorio 1) {
				System.out.println("Haz ganado(*^_^)");
			}else if(opcion == 3 && aleatorio == 2) {
				System.out.println("Haz ganado(*¬‿¬)");
			}else if(opcion == 1 && aleatorio == 3) {
				System.out.println("Haz ganado (*^_^)");
			}else if(opcion == 1 && aleatorio == 2) {
				System.out.println("Perdiste (╯°□°）╯");
			}else if(opcion == 3 && aleatorio == 1) {
				System.out.println("Perdiste ಥ_ಥ");
			}else if(opcion == 2 && aleatorio == 3) {
				System.out.println("Perdiste ಥ_ಥ");
			}else if(opcion == aleatorio) {
				System.out.println("Empate (●'◡'●)");
			}
		}while(opcion  != 0);
		
		
		
		
			
		
				
				
				
			}
				
			}
						
						
			}
				
				
				
			}
			
				
			
				
					
					
	
				
			
		
		
		
