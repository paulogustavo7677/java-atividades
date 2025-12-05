package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB23 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros  - RA:0025756       *");
        System.out.println("* Classe: PGSB23 - Senha correta                    *");
        Scanner entrada = new Scanner(System.in);
        String senhaCorreta = "0023827";

        String senhaDigitada;
        do {
            System.out.println("Digite a senha: ");
            senhaDigitada = entrada.nextLine();
            if (!senhaDigitada.equals(senhaCorreta)) {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        } while(!senhaDigitada.equals(senhaCorreta));

        System.out.println("Acesso permitido!");
        entrada.close();
    }
}