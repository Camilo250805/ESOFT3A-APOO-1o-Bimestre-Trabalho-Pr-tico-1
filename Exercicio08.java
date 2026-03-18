/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que conte o número de vogais em uma string fornecida pelo usuário.
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner

public class Exercicio08 { // Classe principal

    public static void main(String[] args) { // Início do programa

        Scanner sc = new Scanner(System.in); // Cria o Scanner

        String texto; // Variável para guardar a palavra
        int contador = 0; // Contador de vogais

        System.out.print("Escreva uma Palavra "); // Pede a palavra
        texto = sc.nextLine(); // Lê a palavra digitada

        for (int i = 0; i < texto.length(); i++) { // Percorre a string

            char letra = texto.charAt(i); // Pega uma letra por vez

            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'
                    || letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {
                
                contador++; // Soma 1 se for vogal
            }
        }

        System.out.println("Quantidade de vogais da palavra digitada " + contador); // Mostra resultado

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
- Esse código é um programa que conta quantas vogais existem em uma palavra digitada pelo usuário.
- Eu usei o Scanner para ler o texto e um for para percorrer cada letra da palavra.
- Dentro do laço, usei um if para verificar se a letra é uma vogal, tanto maiúscula quanto minúscula.
- Cada vez que encontra uma vogal, o contador aumenta.
- No final, o programa mostra a quantidade de vogais encontradas.
*******************************************************************************/