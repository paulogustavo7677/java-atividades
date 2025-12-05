package Paulo Gustavo Santos Barros;

class PGSB14 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros  - RA:0025756         *");
        System.out.println("* Classe: PGSB14 - Numeros pares de 0 a 50          *");
        System.out.println("Números pares de 0 a 50: ");

        for(int i = 0; i <= 50; ++i) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

    }
}