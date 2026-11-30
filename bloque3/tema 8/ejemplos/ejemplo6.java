package bloque3.tema8.ejemplos;

import java.util.Scanner;

public class ejemplo6 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números? ");
        int n = sc.nextInt();

        int suma = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Número " + i + ": ");
            int numero = sc.nextInt();
            suma += numero;
        }
        System.out.println("Suma: " + suma);
    }
    }

