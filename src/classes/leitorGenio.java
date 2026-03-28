//Codigo representa um jogo de adivinhação onde o usuário deve adivinhar um número entre 0 e 10.
// O programa gera um número aleatório e compara com o chute do usuário, informando se ele acertou ou errou.
package classes;

import java.util.Scanner;

public class leitorGenio {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in); //cria um objeto da classe Scanner para ler a entrada do usuario
        System.out.println("Advinhe o numero que estou pensando, entre 0 e 10");
        int chute = leitor.nextInt(); //leitor do chute do usuario
        int numero = (int) (Math.random() * 11); //gera um numero aleatorio entre 0 e 10, considerando o menor numero igual a 0
        String resultado = (chute == numero)?"Você Acertou!":"Você Errou!"; //se o chute for igual ao numero gerado, resultado recebe "Você Acertou!", senão resultado recebe "Você Errou!"
        System.out.println(resultado);
    }
}
