/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que defina uma interface Veiculo com métodos acelerar() e frear(), e implemente
essa interface em uma classe Carro.
 
*******************************************************************************/
interface Veiculo { // Cria uma interface chamada Veiculo

    void acelerar(); // Método acelerar (sem código)
    void frear(); // Método frear (sem código)

}

class Carro implements Veiculo { // Classe Carro usando a interface Veiculo

    public void acelerar() { // Implementação do método acelerar
        System.out.println("Carro acelera"); // Mostra mensagem
    }

    public void frear() { // Implementação do método frear
        System.out.println("Carro freia"); // Mostra mensagem
    }

}

public class Exercicio13 { // Classe principal

    public static void main(String[] args) { // Início do programa

        Carro c = new Carro(); // Cria objeto da classe Carro

        c.acelerar(); // Chama o método acelerar
        c.frear(); // Chama o método frear

    }
}

/******************************************************************************
- O código mostra um exemplo de interface.
- Primeiro eu criei a interface Veiculo com dois métodos, acelerar e frear.
- Depois criei a classe Carro que usa essa interface e implementa os dois métodos.
- No programa principal eu criei um objeto Carro e chamei os métodos acelerar e frear.
- Esse exemplo mostra como usar interface e implementação em Java.
 
*******************************************************************************/