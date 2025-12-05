package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB30 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756           *");
        System.out.println("* Classe: PGSB30 - Menu até escolher sair                 *");
        Scanner entrada = new Scanner(System.in);
        int opcao = 0;

        while(opcao != 4) {
            System.out.println("\n==== MENU ====");
            System.out.println(" 1 - Opção 1 ");
            System.out.println(" 2 - Opção 2 ");
            System.out.println(" 3 - Opção 3 ");
            System.out.println(" 4 - Sair ");
            System.out.println("Escolha uma opção: ");
            opcao = entrada.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu a opção 1. ");
                    break;
                case 2:
                    System.out.println("Você escolheu a opção 2.");
                    break;
                case 3:
                    System.out.println("Você esclheu a opção 3.");
                    break;
                case 4:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        entrada.close();
    }
}

