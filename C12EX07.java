package Etapa3;

import java.util.*;

public class C12EX07 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] nome = new String[50];
        String[] conceito = new String[50];
        int nota;

        for (int i = 0; i < nome.length; i++) {
            System.out.print("Informe nome do aluno: ");
            nome[i] = teclado.nextLine();
            System.out.print("Informe a nota do aluno: ");
            nota = teclado.nextInt();
            teclado.nextLine();
            if (nota <= 30) {
                conceito[i] = "D";
            } else if (nota <= 60) {
                conceito[i] = "C";
            } else if (nota <= 80) {
                conceito[i] = "B";
            } else {
                conceito[i] = "A";
            }
        }

        for (int i = 0; i < nome.length; i++) {
            System.out.println("Nome: " + nome[i] + " | Conceito: " + conceito[i]);
        }

        teclado.close();
    }
}
