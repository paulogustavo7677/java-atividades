package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB34 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756          *");
        System.out.println("* Classe: PGSB34 -  Pedir senha até aceitar               *");
        Scanner input = new Scanner(System.in);

        int senha;
        do {
            System.out.println("Digite a senha: ");
            senha = input.nextInt();
            if (senha != 1111) {
                System.out.println("Senha incorreta. Tente novamente.");
            }
        } while(senha != 111);

        System.out.println("Acesso liberado!");
        input.close();
    }
}
