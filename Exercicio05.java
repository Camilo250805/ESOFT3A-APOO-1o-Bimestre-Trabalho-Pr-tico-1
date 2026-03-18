/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que exiba apenas os números pares de 1 a 20.
*******************************************************************************/
public class Exercicio05 { // Classe principal

    public static void main(String[] args) { // Início do programa

        for (int i = 1; i <= 20; i++) { // Começa em 1 e vai até 20

            if (i % 2 == 0) { // Verifica se o número é par
                System.out.println(i); // Mostra o número
            }

        }

    }
}

/******************************************************************************
- Esse código é um programa que mostra os números pares de 1 até 20.
- Eu usei um for para repetir os números de 1 até 20.
- Dentro do laço, usei um if para verificar se o número é par, vendo se ele é divisível por 2.
- Se for par, o número é mostrado na tela.
- Assim o programa imprime apenas os números pares.
*******************************************************************************/