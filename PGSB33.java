package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB33 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756          *");
        System.out.println("* Classe: PGSB33 -  Menu com opção de sair               *");
        Scanner input = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 2) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            } else if (opcao == 2) {
                System.out.println("Saindo... Até logo!");
            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }

        input.close();
    }
}
