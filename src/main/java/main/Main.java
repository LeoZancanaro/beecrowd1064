package main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n;
        int contador = 0;
        double media = 0.0;
        int i;

        for (i = 1; i <= 6; i++) {
            n = sc.nextDouble();
            if (n > 0) {
                contador++;
                media += n;
            }
        }
        System.out.println(contador + " valores positivos");
        System.out.printf("%.1f%n", (media / contador));
    }
}
