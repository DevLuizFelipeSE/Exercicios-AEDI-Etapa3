package Etapa3;

import java.util.*;

public class C13EX02 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int x;
        double fX;

        do {
            System.out.print("Insira o valor de X: ");
            x = teclado.nextInt();
            if (x != -1) {
                System.out.println("F(x) = " + C13EX02Class.fX(x));
            }
        } while (x != -1);

        teclado.close();
    }
}
