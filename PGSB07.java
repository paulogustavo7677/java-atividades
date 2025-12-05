package Paulo Gustavo Santos Barros;

import java.util.Scanner;

public class PGSB07 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Paulo Gustavo Santos Barros - RA:0025756         *");
        System.out.println("* Classe: PGSB07 - Triângulo Válido                 *");
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o primeiro lado: ");
        double lado1 = entrada.nextDouble();
        System.out.println("Digite o segundo lado: ");
        double lado2 = entrada.nextDouble();
        System.err.println("Digite o terceiro lado: ");
        double lado3 = entrada.nextDouble();
        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
            System.out.println("Os lados formam um triângulo!");
            if (lado1 == lado2 && lado2 == lado3) {
                System.out.println("Triângulo Equilatero (todos os lados iguais ).");
            } else if (lado1 != lado2 && lado1 != lado3 && lado2 != lado3) {
                System.out.println("Triângulo Escaleno (todos os lados diferentes).");
            } else {
                System.out.println("Triângulo Isóceles (dois lados iguais).");
            }
        } else {
            System.out.println(" Os lados NÃO formam um triângulo.");
        }

        entrada.close();
    }
}