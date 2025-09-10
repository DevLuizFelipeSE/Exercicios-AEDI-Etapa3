package Etapa3;
import java.util.*;
public class C12EX03 {

//     ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] val = new int[10];

        for (int i = 0; i < val.length; i++) {
            System.out.print("Informe um número inteiro: ");
            val[i] = teclado.nextInt();
        }

        for (int i = 0; i < val.length; i++) {
            System.out.println(Math.pow(val[i], 2));
        }

        teclado.close();
    }
}
