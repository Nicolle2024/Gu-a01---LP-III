package actv1;

import java.util.Scanner;

public class ArregloNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Ingrese 10 numeros en orden ascendente:");

        for (int i = 0; i < 10; i++) {
            boolean valido = false;
            while (!valido) {
                System.out.print("Numero " + (i+1) + ": ");
                int num = sc.nextInt();

                if (i == 0 || num > numeros[i-1]) {
                    numeros[i] = num;
                    valido = true;
                } else {
                    System.out.println("El numero debe ser mayor que el anterior (" + numeros[i-1] + "). Intente de nuevo.");
                }
            }
        }

        System.out.println("\nLos numeros ingresados son:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }
    }
}
