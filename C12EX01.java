package Etapa3;

import java.util.Scanner;

public class C12EX01 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int val[] = new int[10];
        int cont = 0;

        for (int i = 1; i <= val.length; i++) {

            System.out.print("Informe um número inteiro: ");
            val[i] = teclado.nextInt();

            if (val[i] % 5 == 0 && val[i] % 7 == 0) {

                cont++;

            }
        }

        System.out.println("Quantidade de divisores de 5 e 7 ao mesmo tempo: " + cont);

        teclado.close();

    }
}
