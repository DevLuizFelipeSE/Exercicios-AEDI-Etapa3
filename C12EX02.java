package Etapa3;

import java.util.Scanner;

public class C12EX02 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] val = new int[10];

        for (int i = 0; i < val.length; i++) {
            System.out.print("Informe um número inteiro: ");
            val[i] = teclado.nextInt();
        }

        for (int i = 0; i < val.length ; i++) {
            if (val[i] > 5 && val[i] < 10) {
                System.out.print(val[i] + " ");
            }
        }

        teclado.close();
    }
}
