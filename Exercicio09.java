/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo:  Criar uma calculadora simples de quatro operações (+ - * /). 
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner

public class Exercicio09 { // Classe principal

    public static void main(String[] args) { // Início do programa

        Scanner sc = new Scanner(System.in); // Cria o Scanner

        double n1, n2, resultado; // Variáveis para números
        char op; // Variável para operação

        System.out.print("Primeiro numero ");
        n1 = sc.nextDouble();

        System.out.print("Segundo numero ");
        n2 = sc.nextDouble();

        System.out.print("operação (+ - * /) ");
        op = sc.next().charAt(0); // Lê o símbolo da operação

        if (op == '+') { // Soma
            resultado = n1 + n2;
            System.out.println("Resultado: " + resultado);
        }

        else if (op == '-') { // Subtração
            resultado = n1 - n2;
            System.out.println("Resultado: " + resultado);
        }

        else if (op == '*') { // Multiplicação
            resultado = n1 * n2;
            System.out.println("Resultado: " + resultado);
        }

        else if (op == '/') { // Divisão
            resultado = n1 / n2;
            System.out.println("Resultado: " + resultado);
        }

        else { // Caso digite errado
            System.out.println("Operação inválida");
        }

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
- Esse código é um programa que funciona como uma calculadora simples.
- Eu usei o Scanner para ler dois números e também o símbolo da operação que o usuário quer fazer.
- Depois usei if e else if para verificar qual operação foi escolhida, podendo ser soma, subtração, multiplicação ou divisão.
- O programa faz o cálculo e mostra o resultado na tela.
- Se o usuário digitar uma operação inválida, o programa avisa.
- No final, o Scanner é fechado para encerrar corretamente.
*******************************************************************************/