package Etapa3;
import java.util.*;
public class C13EX03 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num, pos = 0;

        System.out.print("Insira um número entre 0 e 999999999: ");
        do {
            num = teclado.nextInt();
            if (num < 0 || num > 999999999)
                System.out.print("INCORRETO! Insira um número entre 0 e 999999999: ");
        }while (num < 0 || num > 999999999);

        if (num <= 9){
            System.out.println("Possui somente um dígito!");
        } else if (num <= 99) {
            System.out.print("Insira a posição entre 1 e 2 (em ordem inversa): ");
            pos = teclado.nextInt();
        } else if (num <= 999) {
            System.out.print("Insira a posição entre 1 e 3 (em ordem inversa): ");
            pos = teclado.nextInt();
        } else if (num <= 9999) {
            System.out.print("Insira a posição entre 1 e 4 (em ordem inversa): ");
            pos = teclado.nextInt();
        } else if (num <= 99999){
            System.out.print("Insira a posição entre 1 e 5 (em ordem inversa): ");
            pos = teclado.nextInt();
        } else if (num <= 999999) {
            System.out.print("Insira a posição entre 1 e 6 (em ordem inversa): ");
            pos = teclado.nextInt();
        } else if (num <= 9999999) {
            System.out.print("Insira a posição entre 1 e 7 (em ordem inversa): ");
            pos = teclado.nextInt();
        } else if (num <= 99999999) {
            System.out.print("Insira a posição entre 1 e 8 (em ordem inversa): ");
            pos = teclado.nextInt();
        } else {
            System.out.print("Insira a posição entre 1 e 9 (em ordem inversa): ");
            pos = teclado.nextInt();
        }

        System.out.println("Retorno: "+decompositor(num, pos));
    }
    public static int decompositor (int num, int pos){
        return num / (int) Math.pow(10, pos -1) % 10;
    }
}


