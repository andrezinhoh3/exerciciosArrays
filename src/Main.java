import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //1
        int[] numeros = new int[5];
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
        //2
        //Crie um vetor de 10 posições do tipo int. Solicite ao usuário que informe os
        // 10 valores e, ao final, exiba todos os números digitados usando um laço for.
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe 10 posicao");
        int[] posicoes = new int[10];
        for (int i = 0; i < 10; i++) {
            posicoes[i] = sc.nextInt();

        }
        for (int i = 0; i < posicoes.length; i++) {
            System.out.println(posicoes[i]);
        }

        //3
        //Crie um vetor de 4 posições com valores definidos pelo usuário
        // e calcule a soma de todos os elementos.

        int[] posicao = new int[4];
        posicao[0] = 4;
        posicao[1] = 8;
        posicao[2] = 12;
        posicao[3] = 20;

        for (int i = 0; i < posicao.length; i++) {
            System.out.println(posicao[i] + posicao[i]);
        }

        //4
        //Preencha um vetor com 6 números inteiros definidos pelo usuário.
        // Em seguida, mostre qual é o maior valor presente no vetor.

        int[] numeros4 = new int[6];
        numeros4[0] = 5;
        numeros4[1] = 8;
        numeros4[2] = 12;
        numeros4[3] = 45;
        numeros4[4] = 10;
        numeros4[5] = 2;

        int numeroMaior = 0; // Criar uma variavel que recebe 0


        for (int i = 0; i < numeros4.length; i++) {
            if (numeros4[i] > numeroMaior) {  // numero4 é maior que a variavel numeroMaior?
                numeroMaior = numeros4[i];   // numeroMaior recebe numero4[i]
            }

        }

        System.out.println(numeroMaior);  // printa fora dos colchete.

        //Crie um vetor com 10 números inteiros (digitados pelo usuário).
        // Conte e mostre quantos desses números são pares.

        int[] vetor = new int[10];
        int numeroPar = 0;
        int numeroImpar ;

        System.out.println("Digite um número: ");
        int numero0 = sc.nextInt();

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 0) {
                numeroPar++;
            }
        }





        }
    }


































