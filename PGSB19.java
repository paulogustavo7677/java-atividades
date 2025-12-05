package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB19 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756      *");
        System.out.println("* Classe: PGSB19 - Verificar se um número é primo   *");
        System.out.print("Digite um número: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        boolean primo = true;
        if (n <= 1) {
            primo = false;
        } else {
            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    primo = false;
                    break;
                }
            }
        }
        if (primo) {
            System.out.println(n + " é um número primo.");
        } else {
            System.out.println(n + " não é um número primo.");
        }
        input.close();
    }
}