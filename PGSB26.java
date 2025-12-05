package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB26 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756    *");
        System.out.println("* Classe: PGSB26 - Número primo                     *");
        Scanner entrada = new Scanner(System.in);
        int i = 1;
        int divisores = 0;
        System.out.println("Digite um número: ");

        int numero;
        for(numero = entrada.nextInt(); i <= numero; ++i) {
            if (numero % i == 0) {
                ++divisores;
            }
        }

        if (divisores == 2) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo");
        }

        entrada.close();
    }
}
