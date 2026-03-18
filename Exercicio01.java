/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que receba dois números inteiros e exiba a soma deles. 
*******************************************************************************/
import java.util.Scanner; // Importa a classe Scanner para ler dados do teclado

public class Exercicio01 { // Declara a classe principal chamada Exercicio01
    
    public static void main(String[] args) { // Método principal, onde o programa começa
        
        Scanner sc = new Scanner(System.in); // Cria um objeto Scanner para ler o que o usuário digitar
        
        int n1, n2, soma; // Declara três variáveis inteiras
        
        System.out.print("Digite um numero"); // Mostra mensagem na tela
        n1 = sc.nextInt(); // Lê o primeiro número digitado
        
        System.out.print("Agora outro numero "); // Mostra mensagem na tela
        n2 = sc.nextInt(); // Lê o segundo número digitado
        
        soma = n1 + n2; // Soma os dois números
        
        System.out.println("A soma é " + soma); // Mostra o resultado na tela
        
        sc.close(); // Fecha o Scanner (boa prática)
    }
}

/******************************************************************************
- Nesse código eu fiz um programa que soma dois números digitados pelo usuário.
- Eu usei o Scanner para ler os valores do teclado, depois criei três variáveis para guardar os números e a soma.
- O programa pede dois números, faz a soma e mostra o resultado na tela.
- No final, o Scanner é fechado para finalizar o programa corretamente. 
*******************************************************************************/

