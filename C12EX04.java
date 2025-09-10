package Etapa3;

import java.util.*;

public class C12EX04 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] corredores = new int[20];

        for (int i = 0; i < corredores.length; i++) {
            System.out.print("Informe o número do " + (i + 1) + " colocado: ");
            corredores[i] = teclado.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            System.out.println("Posição " + (i + 1) + ": " + corredores[i] + " e " + corredores[i + 10]);
        }

        teclado.close();
    }
}
