package Paulo Gustavo Santos Barros;

import java.util.Scanner;

public class PGSB08 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Paulo Gustavo Santos Barros - RA:0025756      *");
        System.out.println("* Classe: PGSB08 - Login simples                    *");
        Scanner entrada = new Scanner(System.in);
        String usuarioCorreto = "Laryssa";
        String senhaCorreta = "0023827";
        System.out.println("Digite o usuário: ");
        String usuario = entrada.next();
        System.out.println("Digite a senha: ");
        String senha = entrada.next();
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login realizado com sucesso! ");
        } else {
            System.out.println("Usuário ou senha incorretos");
        }

        entrada.close();
    }
}
