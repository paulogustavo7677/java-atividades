package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB24 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros  - RA:0025756    *");
        System.out.println("* Classe: PGSB24 - Verificar se um número é pisitivo*");
        Scanner entrada = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número: ");
            numero = entrada.nextInt();
            if (numero <= 0) {
                System.out.println("Número não é positivo. Tente novamente.");
            }
        } while(numero <= 0);

        System.out.println("Número positivo digitado: " + numero);
        entrada.close();
    }
}
