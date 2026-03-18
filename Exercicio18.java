/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Desenvolva um programa que conte quantas palavras existem em uma string fornecida pelo usuário.
 
*******************************************************************************/
import java.util.Scanner;

public class Exercicio18 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String frase;
        int contador = 1; // Começa com 1 palavra

        System.out.print("Ecreva uma frease ");
        frase = sc.nextLine();

        for (int i = 0; i < frase.length(); i++) {

            if (frase.charAt(i) == ' ') { // Se achar espaço
                contador++; // Soma uma palavra
            }
        }

        System.out.println("Essa frase contem " + contador);

        sc.close();
    }
}

/******************************************************************************
- E um programa que conta quantas palavras existem em uma frase.
- Eu usei o Scanner para ler a frase digitada pelo usuário.
- Depois usei um for para percorrer cada caractere da frase.
- Sempre que o programa encontra um espaço, ele conta como uma nova palavra.
- No final, ele mostra a quantidade de palavras e fecha o Scanner.
*******************************************************************************/


