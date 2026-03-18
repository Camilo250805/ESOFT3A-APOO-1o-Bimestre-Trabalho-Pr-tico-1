/******************************************************************************
Curso: Engenharia de Software
Disciplina: Análise e Projeto Orienta a Objetos
Professor: José Carlos Flores
Turma: ESOFT3A
Componentes:
 26007461-2 - Guilherme Camilo de Araujo
 25125961-2 - Elias Borges Neckel
 
Data: 15 de Março de 2026
Descritivo: Escreva um programa que use herança para criar uma classe Aluno que herda de Pessoa e adiciona um
atributo matricula. 
*******************************************************************************/
class Pessoa { // Classe base

    String nome; // Atributo nome
    int idade; // Atributo idade

    void mostrarPessoa() { // Método para mostrar dados
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }
}

class Aluno extends Pessoa { // Aluno herda de Pessoa

    String matricula; // Novo atributo

    void mostrarAluno() { // Método para mostrar tudo
        mostrarPessoa(); // Mostra nome e idade
        System.out.println("Matricula: " + matricula);
    }
}

public class Exercicio12 { // Classe principal

    public static void main(String[] args) {

        Aluno a1 = new Aluno(); // Cria objeto Aluno

        a1.nome = "Elias"; // Herdado de Pessoa
        a1.idade = 20; // Herdado de Pessoa
        a1.matricula = "25125960-2"; // Da classe Aluno

        a1.mostrarAluno(); // Mostra tudo

    }
}

/******************************************************************************
- Primeiro eu criei a classe Pessoa com nome e idade, e um método para mostrar esses dados.
- Depois criei a classe Aluno que herda de Pessoa e adiciona o atributo matrícula.
- No programa principal eu criei um objeto Aluno, defini os valores e chamei o método para mostrar todas as informações.
- Esse exemplo mostra como uma classe pode herdar características de outra.
*******************************************************************************/