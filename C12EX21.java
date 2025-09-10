package Etapa3;

import java.util.*;

public class C12EX21 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] num = new int[20];

        for (int i = 0; i < num.length; i++) {
            System.out.print("Informe um número inteiro: ");
            num[i] = teclado.nextInt();
        }

        for (int i = 0; i < num.length; i += 2) {
            System.out.print(num[i] + " ");
        }
        for (int i = 1; i < num.length; i += 2) {
            System.out.print(num[i] + " ");
        }

        teclado.close();
    }
}
