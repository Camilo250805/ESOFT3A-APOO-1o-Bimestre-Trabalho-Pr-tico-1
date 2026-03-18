/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que calcule a média de três notas fornecidas pelo usuário. 
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner para ler o teclado

public class Exercicio03 { // Classe principal

    public static void main(String[] args) { // Início do programa

        Scanner sc = new Scanner(System.in); // Cria o Scanner

        double n1, n2, n3, media; // Variáveis para as notas e para a média

        System.out.print("Nota primeiro trimestre "); // Pede a primeira nota
        n1 = sc.nextDouble(); // Lê a primeira nota

        System.out.print("Nota segundo trimestre "); // Pede a segunda nota
        n2 = sc.nextDouble(); // Lê a segunda nota

        System.out.print("Nota terceiro trimestre "); // Pede a terceira nota
        n3 = sc.nextDouble(); // Lê a terceira nota

        media = (n1 + n2 + n3) / 3; // Calcula a média

        System.out.println("A media dos trimestres :  " + media); // Mostra o resultado

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
Esse código é um programa que calcula a média de três notas.
Eu usei o Scanner para ler as três notas digitadas pelo usuário e guardei cada uma em uma variável.
Depois fiz o cálculo da média somando as três notas e dividindo por três.
Por fim, o programa mostra o resultado na tela e fecha o Scanner para finalizar corretamente. 
*******************************************************************************/