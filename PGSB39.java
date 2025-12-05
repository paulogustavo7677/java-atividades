package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB39 {
    static void main() {
        System.out.println("***********************************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros- RA:0025756                   *");
        System.out.println("* Classe: PGSB39 - Ler números e mostrar o maior (até digitar negativo)*");
        Scanner input = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número (negativo para sair) : ");
            numero = input.nextInt();
        } while(numero >= 0);

        System.out.println("Nenhum número positivo foi digitado.");

        input.close();
    }
}