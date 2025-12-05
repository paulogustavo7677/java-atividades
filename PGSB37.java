package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB37 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros  - RA:0025756         *");
        System.out.println("* Classe: PGSB37 - Soma até o número ser múltiplo de 10   *");
        Scanner input = new Scanner(System.in);
        int soma = 0;

        int numero;
        do {
            System.out.println("Digite um número: ");
            numero = input.nextInt();
            soma += numero;
        } while(numero % 10 != 0);

        System.out.println("Você digitou um múltiplo de 10!");
        System.out.println("A soma total dos números digitados é: " + soma);
        input.close();
    }
}