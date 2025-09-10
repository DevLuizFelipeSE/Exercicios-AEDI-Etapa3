package Etapa3;

import java.util.*;

public class C13EX04 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random rand = new Random();

        int guess, num;

        do {
            num = rand.nextInt(101);
            System.out.println("Tente acertar o número! (-1 para fechar)");
            System.out.print("Insira o número: ");
            guess = teclado.nextInt();

            if (guess != -1) {
                while (guess != num) {
                    if (guess > num) {
                        System.out.println("Tá mais pra baixo!");
                        System.out.println("Insira outro número: ");
                        guess = teclado.nextInt();
                    }
                    if (guess < num) {
                        System.out.print("Tá mais pra cima!");
                        System.out.println("Insira outro número: ");
                        guess = teclado.nextInt();
                    }

                }
            }
            if (guess == num) {
                System.out.println("Certo! Tente outra vez.");
            }
        } while (guess != -1);
        teclado.close();
    }
}
