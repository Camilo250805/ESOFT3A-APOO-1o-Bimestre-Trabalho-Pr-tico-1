/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que defina uma classe Pessoa com atributos nome e idade, e métodos para exibir
esses atributos 
*******************************************************************************/
class Pessoa { // Cria a classe Pessoa

    String nome; // Atributo nome
    int idade; // Atributo idade

    void mostrarDados() { // Método para mostrar os dados
        System.out.println("Nome " + nome);
        System.out.println("Idade " + idade);
    }
}

public class Exercicio11 { // Classe principal

    public static void main(String[] args) { // Início do programa

        Pessoa p1 = new Pessoa(); // Cria um objeto da classe Pessoa

        p1.nome = "Guilherme"; // Define o nome
        p1.idade = 20; // Define a idade

        p1.mostrarDados(); // Chama o método para mostrar

    }
}

/******************************************************************************
- Um programa que cria uma classe chamada Pessoa com nome e idade.
- Dentro da classe eu criei um método para mostrar esses dados na tela.
- No programa principal eu criei um objeto da classe Pessoa, defini o nome e a idade, e depois chamei o método para exibir as informações.
- Esse exemplo mostra como funciona a criação de classes e objetos em Java.
*******************************************************************************/

