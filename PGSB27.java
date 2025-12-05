package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB27 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756             *");
        System.out.println("* Classe: PGSB27 -Quantidade de números ímpares digitados *");
        Scanner entrada = new Scanner(System.in);
        int contador = 1;

        int impares;
        for(impares = 0; contador <= 10; ++contador) {
            System.out.println("Digite o " + contador + " º número: ");
            int numero = entrada.nextInt();
            if (numero % 2 != 0) {
                ++impares;
            }
        }

        System.out.println("Quantidade de números ímpares digitados: " + impares);
        entrada.close();
    }
}
