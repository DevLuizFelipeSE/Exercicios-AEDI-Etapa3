package Etapa3;

import java.util.*;

public class C12EX08 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] num = new int[20];

        for (int i = 0; i < num.length; i++) {
            System.out.print("Informe um número inteiro: ");
            num[i] = teclado.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            System.out.println("Soma " + (i + 1) + " = " + (num[i] + num[i + 10]));
        }

        teclado.close();
    }
}
