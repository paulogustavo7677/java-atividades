package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB32 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros  - RA:0025756         *");
        System.out.println("* Classe: PGSB32 - Tabuada                               *");
        Scanner entrada = new Scanner(System.in);
        int i = 1;
        System.out.println("Digite um número para ver a tabuada: ");
        int numero = entrada.nextInt();
        System.out.println("\nTabuada do " + numero + " : ");

        while(i <= 10) {
            System.out.println(numero + " x " + i + " = " + numero * i);
            ++i;
        }

        entrada.close();
    }
}
