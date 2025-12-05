package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB38 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756         *");
        System.out.println("* Classe: PGSB38 - Confirmar saida com s                  *");
        Scanner input = new Scanner(System.in);

        char opcao;
        do {
            System.out.println("===== MENU =====");
            System.out.println("1 - Ver mensagem");
            System.out.println("2 - Outra opção");
            System.out.println("S - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.next().toLowerCase().charAt(0);
            switch (opcao) {
                case '1' -> System.out.println("Você escolheu a opçao 1!");
                case '2' -> System.out.println("Você escolheu a opçao 2!");
                case 's' -> System.out.println("Saindo do programa...");
                default -> System.out.println("Opção inválida! Tente novamente. ");
            }

            System.out.println();
        } while(opcao != 's');

        input.close();
    }
}
