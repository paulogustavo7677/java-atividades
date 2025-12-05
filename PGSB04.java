package Paulo Gustavo Santos Barros;

import java.util.Scanner;

public class PGSB04 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756        *");
        System.out.println("* Classe: PGSB04 - Pode votar?                      *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();
        if (idade >= 18) {
            System.out.println("Você pode votar! =)");
        } else {
            System.out.println("Você ainda não pode votar! =(");
        }

        scanner.close();
    }
}
