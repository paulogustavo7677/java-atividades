package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB11 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756        *");
        System.out.println("* Classe: PGSB11 - Ano bissexto                     *");
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um ano: ");
        int ano = input.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println(ano + " é um ano bissexto.");
        } else {
            System.out.println(ano + " não é um ano bissexto.");
        }

        input.close();
    }
}
