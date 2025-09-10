package Etapa3;

import java.util.*;

public class C12EX06 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] mes = new String[12];

        for (int i = 0; i < mes.length; i++) {
            System.out.print("Informe mês: ");
            mes[i] = teclado.nextLine();
        }

        for (int i = mes.length - 1; i >= 0; i--) {
            System.out.print(mes[i] + " ");
        }

        teclado.close();
    }
}
