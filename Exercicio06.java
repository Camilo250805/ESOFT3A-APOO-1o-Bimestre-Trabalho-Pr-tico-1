/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que leia 5 números do usuário e os armazene em um array, depois exiba todos os
números.
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner

public class Exercicio06 { // Classe principal

    public static void main(String[] args) { // Início do programa

        Scanner sc = new Scanner(System.in); // Cria o Scanner

        int[] numeros = new int[5]; // Cria um array para guardar 5 números

        // Ler os números
        for (int i = 0; i < 5; i++) { // Repete 5 vezes
            System.out.print("escolha um numero "); // Pede número
            numeros[i] = sc.nextInt(); // Guarda no array
        }

        // Mostrar os números
        System.out.println("numeros escolhidos");

        for (int i = 0; i < 5; i++) { // Repete 5 vezes
            System.out.println(numeros[i]); // Mostra cada número
        }

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
- Esse código é um programa que lê cinco números digitados pelo usuário e guarda eles em um array.
- Eu usei o Scanner para ler os números e um for para repetir cinco vezes e armazenar cada valor no array.
- Depois usei outro for para mostrar todos os números que foram digitados.
- No final, o Scanner é fechado para encerrar o programa corretamente.
*******************************************************************************/