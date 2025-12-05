package Paulo Gustavo Santos Barros ;

import java.util.Scanner;

public class PGSB02 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barroso  - RA:0025756 *");
        System.out.println("* Classe: PGSB02 - Par ou impar                     *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é impar.");
        }

        scanner.close();
    }
}