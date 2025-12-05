
package Paulo Gustavo Santos Barros;

import java.util.Scanner;

public class PGSB01 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Paulo Gustavo Santos Barros - RA:0025756   *");
        System.out.println("* Classe: PGSB01 - Numero positivo ou negativo - if *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número: ");
        double numero = scanner.nextDouble();
        if (numero > (double)0.0F) {
            System.out.println("O número é positivo.");
        } else if (numero < (double)0.0F) {
            System.out.println("O número é negativo");
        }

        scanner.close();
    }
}
