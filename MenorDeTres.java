package actv1;

import java.util.Scanner;

	public class MenorDeTres {
	    
	    public static double menor(double a, double b, double c) {
	        double min = a; 

	        if (b < min) {
	            min = b;
	        }
	        if (c < min) {
	            min = c;
	        }

	        return min; 
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in); 

	        System.out.print("Ingrese el primer número: ");
	        double x = sc.nextDouble();

	        System.out.print("Ingrese el segundo número: ");
	        double y = sc.nextDouble();

	        System.out.print("Ingrese el tercer número: ");
	        double z = sc.nextDouble();

	        double resultado = menor(x, y, z);

	        System.out.println("El menor de los tres números es: " + resultado);
	        
	        sc.close(); 
	    }
	}
