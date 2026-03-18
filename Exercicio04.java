/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Faça um programa que converta uma temperatura em graus Celsius para Fahrenheit, utilizando a fórmula:
F = (C × 9/5) + 32. 
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner para ler o teclado

public class Exercicio04 { // Classe principal

    public static void main(String[] args) { // Início do programa

        Scanner sc = new Scanner(System.in); // Cria o Scanner

        double celsius, fahrenheit; // Variáveis para guardar os valores

        System.out.print("Temperatura de Hoje "); // Pede a temperatura
        celsius = sc.nextDouble(); // Lê o valor digitado

        fahrenheit = (celsius * 9/5) + 32; // Fórmula de conversão

        System.out.println("Temperatura em Fahrenheit " + fahrenheit); // Mostra resultado

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
- Esse código é um programa que converte uma temperatura de Celsius para Fahrenheit.
- Eu usei o Scanner para ler a temperatura digitada pelo usuário e guardei o valor em uma variável.
- Depois apliquei a fórmula de conversão para Fahrenheit.
- Por fim, o programa mostra o resultado na tela e fecha o Scanner para encerrar corretamente.
*******************************************************************************/