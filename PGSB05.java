package Paulo Gustavo Santos Barros;

import java.util.Scanner;

public class PGSB05 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Paulo Gustavo Santos Barros - RA:0025756         *");
        System.out.println("* Classe: PGSB05 - Notas e aprovação                *");
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a primeira nota: ");
        double nota1 = entrada.nextDouble();
        System.out.println("Digite a segunda nota: ");
        double nota2 = entrada.nextDouble();
        double media = (nota1 + nota2) / (double)2.0F;
        System.out.println("Média: " + media);
        if (media >= (double)7.0F) {
            System.out.println("Aprovado!");
        } else if (media >= (double)5.0F) {
            System.out.println("Recuperação!");
        } else {
            System.out.println("Recupeção");
        }

        entrada.close();
    }
}