/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que valide uma senha de acordo com os seguintes critérios:
-Pelo menos 8 caracteres
-Pelo menos uma letra maiúscula
-Pelo menos uma letra minúscula
-Pelo menos um número
 
*******************************************************************************/
import java.util.Scanner;

public class Exercicio16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String senha;

        boolean temMaiuscula = false;
        boolean temMinuscula = false;
        boolean temNumero = false;

        System.out.print("Digite uma senha ");
        senha = sc.nextLine();

        if (senha.length() < 8) {
            System.out.println("Falta ter pelo menos 8 caracteres");
        }

        for (int i = 0; i < senha.length(); i++) {

            char c = senha.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                temMaiuscula = true;
            }

            if (c >= 'a' && c <= 'z') {
                temMinuscula = true;
            }

            if (c >= '0' && c <= '9') {
                temNumero = true;
            }
        }

        if (!temMaiuscula) {
            System.out.println("Falta letra maiuscula");
        }

        if (!temMinuscula) {
            System.out.println("Falta letra minuscula");
        }

        if (!temNumero) {
            System.out.println("Falta numero");
        }

        if (senha.length() >= 8 && temMaiuscula && temMinuscula && temNumero) {
            System.out.println("Senha valida");
        }

        sc.close();
    }
}

/******************************************************************************
- Esse código verifica se uma senha é válida.
- Eu usei o Scanner para ler a senha digitada pelo usuário.
- Depois o programa verifica se a senha tem pelo menos 8 caracteres, uma letra maiúscula, uma minúscula e um número.
- Usei um for para analisar cada caractere da senha.
- Se faltar alguma coisa, o programa avisa o que está faltando, e se estiver tudo certo, mostra que a senha é válida.
- No final, o Scanner é fechado para encerrar o programa.
 
*******************************************************************************/