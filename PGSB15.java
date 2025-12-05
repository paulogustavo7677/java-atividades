package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB15 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756         *");
        System.out.println("* Classe: PGSB15 - Fatorial de um número            *");
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número para caulcular o fatorial: ");
        int numero = input.nextInt();
        int fatorial = 1;
        for(int i = 1; i <= numero; ++i) {
            fatorial *= 1;
        }
        System.out.println("O fatorial de " + numero + "é" + fatorial);
        input.close();
    }
}


