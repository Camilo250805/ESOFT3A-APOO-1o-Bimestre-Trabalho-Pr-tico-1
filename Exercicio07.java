/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que encontre o maior número em um array de inteiros.
*******************************************************************************/
public class Exercicio07 { // Classe principal

    public static void main(String[] args) { // Início do programa

        int[] numeros = {25, 9, 72, 65, 10}; // Array com números inteiros

        int maior = numeros[0]; // Assume que o primeiro número é o maior

        for (int i = 0; i < numeros.length; i++) { // Percorre o array

            if (numeros[i] > maior) { // Se o número atual for maior
                maior = numeros[i]; // Atualiza o maior número
            }

        }

        System.out.println("Maior numero " + maior); // Mostra o maior

    }
}

/******************************************************************************
- E um código que encontra o maior número dentro de um array.
- Primeiro eu criei um array com alguns números e considerei o primeiro como sendo o maior.
- Depois usei um for para percorrer todos os números e um if para verificar se existe algum maior.
- Se encontrar, ele atualiza o valor.
- No final, o programa mostra qual é o maior número.
*******************************************************************************/