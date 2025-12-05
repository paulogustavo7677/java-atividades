package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB35 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756         *");
        System.out.println("* Classe: PGSB35 -  Numero positivo obrigatorio           *");
        Scanner input = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número positivo: ");
            numero = input.nextInt();
            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente");
            }
        } while(numero <= 0);

        System.out.println("Número válido digitado: " + numero);
        input.close();
    }
}

