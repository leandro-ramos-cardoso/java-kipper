// Cálculo da Área de um Trapézio
package modulo02;

import java.util.Scanner;

public class ex004 {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe a base maior do trapézio: ");
        double baseMaior = scanner.nextDouble();

        System.out.println("Informe a base menor do trapézio: ");
        double baseMenor = scanner.nextDouble();

        System.out.println("Informe a altura do trapézio: ");
        double altura = scanner.nextDouble();

        double areaDoTrapezio = ((baseMaior + baseMenor) * altura) / 2;

        System.out.printf("A area do trapézio vale %.2f", areaDoTrapezio);
    }
}