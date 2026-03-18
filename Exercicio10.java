/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que ordene um array de números em ordem crescente. 
*******************************************************************************/
public class Exercicio10 { // Classe principal

    public static void main(String[] args) { // Início do programa

        int[] numeros = {79, 52, 10, 88, 29}; // Array com números

        int temp; // Variável auxiliar para troca

        for (int i = 0; i < numeros.length; i++) { // Primeiro laço

            for (int j = 0; j < numeros.length - 1; j++) { // Segundo laço

                if (numeros[j] > numeros[j + 1]) { // Se o atual for maior que o próximo

                    temp = numeros[j]; // Guarda o valor atual
                    numeros[j] = numeros[j + 1]; // Troca
                    numeros[j + 1] = temp; // Troca

                }
            }
        }

        System.out.println("Numeros em ordem crescente");

        for (int i = 0; i < numeros.length; i++) { // Mostrar array
            System.out.println(numeros[i]);
        }

    }
}

/******************************************************************************
- E um programa que organiza números em ordem crescente.
- Eu criei um array com alguns números e usei dois for para comparar os valores.
- Quando um número é maior que o próximo, eles trocam de posição usando uma variável auxiliar.
- Assim o programa vai organizando até ficar em ordem.
- No final, ele mostra todos os números já ordenados na tela.
*******************************************************************************/