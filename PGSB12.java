package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB12 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756     *");
        System.out.println("* Classe: PGSB12 - Tabuada de um número             *");
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número para ver sua tabuada: ");
        int numero = input.nextInt();
        System.out.println("\n Tabuada do " + numero + ":");
        for(int i = 1; i <= 10; ++i) {
            int resultado = numero * i;
            System.out.println(numero + "x" + i + " =" + resultado);
        }

        input.close();
    }
}