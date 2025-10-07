package AulaJava_18_09;

import java.util.Scanner;

public class Exemplo1_switch_case {
	

	public static void main(String[] args) {
        System.out.println("\n>>> Primeiro exemplo com SWITCH-CASE");
	
		
		//criar um objeto da classe Scanner
        Scanner input = new Scanner(System.in);
		
		System.out.println("Dia da semana (1-7): ");
		int dia = input.nextInt();
		System.out.println("Teste");
	
		switch(dia) {
	case 1:
		System.out.println("Domingo!");
		break;
	case 2:
		System.out.println("Segunda");
		break;
	case 3:
		System.out.println("Terça-Feira");
		break;
	case 4:
		System.out.println("Quarta-Feira!");
		break;
	case 5:
		System.out.println("É hoje...Quinta-Feira");
		break;
	case 6:
		System.out.println("Sextou!");
		break;
	case 7:
		System.out.println("Sábado!");
		break;
	default:
		System.out.println("Dia da semana inválido");
	}
	input.close();
}
}


