package Paulo Gustavo Santos Barros;

import java.util.Scanner;

class PGSB29 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756            *");
        System.out.println("* Classe: PGSB29 - Contar dígitos de um número            *");
        Scanner entrada = new Scanner(System.in);
        int contador = 0;
        System.out.println("Digite um número positivo: ");
        int numero = entrada.nextInt();
        if (numero == 0) {
            contador = 1;
        } else {
            while(numero > 0) {
                numero /= 10;
                ++contador;
            }
        }

        System.out.println("O número tem " + contador + " dígitos. ");
        entrada.close();
    }
}
