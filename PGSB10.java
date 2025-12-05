package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB10 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756    *");
        System.out.println("* Classe: PGSB10 - Ano bissexto                     *");
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um ano: ");
        int ano = input.nextInt();
        if ((ano % 4 != 0 || ano % 100 == 0) && ano % 400 != 0) {
            System.out.println(ano + "Não é um bissexto.");
        } else {
            System.out.println(ano + "É um ano bissexto.");
        }

        input.close();
    }
}