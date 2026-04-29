package estruturaderepetição;

import java.util.Scanner;

public class aprendendofor2 {

	public static void main(String[] args) {
		int numero, resultado;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("informe o número para ver a tabuada:");
		numero = ler.nextInt();
		
		for(int i=1; i<=10; i++) {
			resultado = numero * i;
			System.out.println(numero + "X" + i + "=" + resultado+ "\n");
		}
ler.close();	
	}

}
