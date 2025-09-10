package Etapa3;
import java.util.*;
public class C12EX19 {

//     ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] vet1 = new int[10];
        int[] vet2 = new int[10];

        for (int i = 0; i < vet1.length; i++) {
            System.out.print("Informe um número inteiro: ");
            vet1[i] = teclado.nextInt();
        }

        for (int i = 0, j = 9; i < vet1.length; i++, j--) {
            vet2[i] = vet1 [j];
        }

        for (int i = 0; i < vet1.length; i++) {
            System.out.print(vet2[i]+" ");
        }

        teclado.close();
    }
}
