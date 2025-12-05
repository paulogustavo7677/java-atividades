package Paulo Gustavo Santos Barros;

class PGSB28 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756             *");
        System.out.println("* Classe: PGSB28 - Soma dos pares de 1 e 100              *");
        int numero = 1;

        int soma;
        for(soma = 0; numero <= 100; ++numero) {
            if (numero % 2 == 0) {
                soma += numero;
            }
        }

        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);
    }
}
