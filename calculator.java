package unicuritiba;

import java.util.Scanner;

class application {
	
	public static boolean verificaMaior(int num1, int num2) {
        if (num1 >= num2) {
        	return true;
        }else {return false;}
    }
	
	public static boolean maiorQueZero(int num) {
		if (num >= 0) {
			return true;
		}else {return false;}
	}
	
	public static boolean menorQue100(int soma) {
		if (soma <= 99) {
			return true;
		}else {return false;}
	}
	
	public static void sumNumbers(int number1,int number2) {
		if (verificaMaior(number1,number2)) {
			int soma = number1 + number2;
			if (maiorQueZero(soma)) {
				if (menorQue100(soma)) {
					System.out.println("Resultado = " + soma);
				}else {
						System.out.println("Soma maior que 100 ");
						}
			}else {System.out.println("Soma negativa ");}
		}else {System.out.println("Segundo numero maior que o primeiro ");}
	}
	
	public static void subNumbers(int number1,int number2) {
		if (verificaMaior(number1,number2)) {
			int sub = number1 - number2;
			System.out.println("Resultado = " + sub);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o primeiro numero: ");
		int number1 = scanner.nextInt();
		
		System.out.println("Digite o segundo numero: ");
		int number2 = scanner.nextInt();
		
		System.out.println("Favor digitar:\n"
				+ "1 - soma\n"
				+ "2 - subtracao\n"
				+ "3 - multiplicacao\n"
				+ "4 - divisao ");
		
		int operation = scanner.nextInt();
		
		switch (operation) {
			case 1: {sumNumbers(number1,number2);}
			case 2: {subNumbers(number1,number2);}
			case 3: {}
			case 4: {}
		}
	}
}
