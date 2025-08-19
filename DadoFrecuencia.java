package actv1;


import java.util.Random;

public class DadoFrecuencia {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] frecuencia = new int[6]; 

        for (int i = 0; i < 20000; i++) {
            int cara = rand.nextInt(6) + 1; 
            frecuencia[cara - 1]++; 
        }
   
        System.out.println("Frecuencia de cada cara tras 20,000 lanzamientos:");
        for (int i = 0; i < 6; i++) {
            System.out.println("Cara " + (i + 1) + ": " + frecuencia[i]);
        }
    }
}
