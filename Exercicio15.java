/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Implemente uma calculadora de Índice de Massa Corporal (IMC) que receba peso (kg) e altura (m) e
exiba o resultado com a classificação correspondente (ex: abaixo do peso, normal, etc.).
 
*******************************************************************************/
import java.util.Scanner; // Importa o Scanner

public class Exercicio15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Cria o Scanner

        double peso, altura, imc; // Variáveis

        System.out.print("Seu peso: ");
        peso = sc.nextDouble(); // Lê peso

        System.out.print("Sua altura: ");
        altura = sc.nextDouble(); // Lê altura

        imc = peso / (altura * altura); // Fórmula do IMC

        System.out.println("IMC = " + imc);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        }

        else if (imc < 25) {
            System.out.println("Peso normal");
        }

        else if (imc < 30) {
            System.out.println("Acima do peso");
        }

        else {
            System.out.println("Obeso");
        }

        sc.close(); // Fecha o Scanner
    }
}

/******************************************************************************
- Esse código calcula o IMC, que é o índice de massa corporal.
- Eu usei o Scanner para ler o peso e a altura digitados pelo usuário.
- Depois apliquei a fórmula do IMC, que divide o peso pela altura ao quadrado.
- Em seguida usei if e else para verificar a classificação, como abaixo do peso, normal, sobrepeso ou obesidade.
- No final, o programa mostra o resultado e fecha o Scanner.
 
*******************************************************************************/