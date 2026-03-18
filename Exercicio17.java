/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Desenvolva um jogo onde o computador sorteie um número entre 1 e 100, e o usuário tente adivinhá-lo.
O programa deve dar dicas ("maior" ou "menor") até o acerto.
 
*******************************************************************************/
import java.util.Scanner;
import java.util.Random;

public class Exercicio17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random(); // Para sortear número

        int numero = r.nextInt(100) + 1; // Sorteia de 1 a 100
        int palpite = 0;

        while (palpite != numero) { // Repete até acertar

            System.out.print("Digite um numero ");
            palpite = sc.nextInt();

            if (palpite < numero) {
                System.out.println("Maior");
            }

            else if (palpite > numero) {
                System.out.println("Menor");
            }

            else {
                System.out.println("Acertou");
            }
        }

        sc.close();
    }
}

/******************************************************************************
- Esse código é um jogo onde o computador sorteia um número entre 1 e 100.
- Eu usei o Random para gerar o número aleatório e o Scanner para ler o palpite do usuário.
- Usei um while para repetir até o usuário acertar o número.
- Se o palpite for menor, o programa diz que o número é maior, e se for maior, diz que é menor.
- Quando o usuário acerta, o programa mostra a mensagem de acerto e termina.
- No final, o Scanner é fechado.
*******************************************************************************/



