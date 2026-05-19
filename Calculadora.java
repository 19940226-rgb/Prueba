package Calculadora;

import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Declarar variables
		double num1, num2, resultado;
		int op;
		Scanner sc=new Scanner(System.in);
		System.out.println("****Operaciones basicas****");
		System.out.println("1 suma");
		System.out.println("2 resta");
		System.out.println("3 multiplicacion");
		System.out.println("4 division");
		System.out.println("Digitar numero de la opcion a operar");
		op=sc.nextInt();
		switch(op) {
		case 1:
			System.out.println("Digite el primer numero:");
			num1=sc.nextDouble();
			System.out.println("Digite el segundo numero:");
			num2=sc.nextDouble();
			resultado=num1+num2;
			System.out.println("El resultado de la suma es:"+resultado);
			break;
			case 2:
				System.out.println("Digite el primer numero:");
				num1=sc.nextDouble();
				System.out.println("Digite el segundo numero:");
				num2=sc.nextDouble();
				resultado=num1-num2;
				System.out.println("El resultado de la resta es:"+resultado);
				break;
				case 3:
					System.out.println("Digite el primer numero:");
					num1=sc.nextDouble();
					System.out.println("Digite el segundo numero:");
					num2=sc.nextDouble();
					resultado=num1*num2;
					System.out.println("El resultado de la multiplicacion es:"+resultado);
					break;
					case 4:
						System.out.println("Digite el primer numero:");
						num1=sc.nextDouble();
						System.out.println("Digite el segundo numero:");
						num2=sc.nextDouble();
						if(num2!=0) {
							resultado=num1/num2;
							System.out.println("El resultado de la division es:"+resultado);
						}else {
							System.out.println("No se puede dividir entre cero");
						}
						break;
						default:
							System.out.println("Opcion no valida");
							break;
		};
		    
				
				
			
		
		
	}

}
