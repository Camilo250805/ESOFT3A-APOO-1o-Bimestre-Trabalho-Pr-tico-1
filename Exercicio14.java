/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que solicite um número inteiro e exiba sua tabuada de 1 a 10.
 
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner

public class Exercicio14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Cria o Scanner

        int num; // Variável para o número

        System.out.print("Digite um numero");
        num = sc.nextInt(); // Lê o número

        for (int i = 1; i <= 10; i++) { // Repete de 1 até 10

            System.out.println(num + " x " + i + " = " + (num * i)); // Tabuada

        }

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
- E um programa que mostra a tabuada de um número.
- Eu usei o Scanner para ler o número digitado pelo usuário.
- Depois usei um for para repetir de 1 até 10 e fazer as multiplicações.
- Em cada repetição o programa calcula e mostra o resultado da tabuada na tela.
- No final, o Scanner é fechado para encerrar o programa corretamente.
*******************************************************************************/