package Paulo Gustavo Santos Barros;

class PGSB13 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros  - RA:0025756     *");
        System.out.println("* Classe: PGSB13 - Calcule a soma de 1 até 100      *");
        int soma = 0;

        for(int i = 1; i <= 100; ++i) {
            soma += i;
        }

        System.out.println("A soma dos 100 primeiros números naturais é: " + soma);
    }
}
