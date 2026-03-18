/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que leia um número inteiro e informe se ele é par ou ímpar 
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner para ler o que o usuário digitar

public class Exercicio02 { // Classe principal do programa

    public static void main(String[] args) { // Método principal, onde o programa começa

        Scanner sc = new Scanner(System.in); // Cria o Scanner para ler o teclado

        int numero; // Cria uma variável inteira chamada numero

        System.out.print("Digite um numero inteiro "); // Mostra uma mensagem na tela
        numero = sc.nextInt(); // Lê o número digitado e guarda na variável numero

        if (numero % 2 == 0) { // Verifica se o resto da divisão por 2 é igual a 0
            System.out.println("O numero e par"); // Se for, mostra que é par
        } else { // Caso contrário
            System.out.println("O numero e impar"); // Mostra que é ímpar
        }

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
- O código é um programa que verifica se um número é par ou ímpar.
- Eu usei o Scanner para ler um número digitado pelo usuário e guardei esse valor em uma variável.
- Depois usei um if para verificar se o número é divisível por 2.
- Se for, o programa mostra que o número é par, senão mostra que é ímpar.
- No final, o Scanner é fechado para encerrar o programa corretamente. 
*******************************************************************************/