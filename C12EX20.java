package Etapa3;
import java.util.*;
public class C12EX20 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] vet1 = new int[10];
        int cont = 0;
        double media, soma = 0;

        for (int i = 0; i < vet1.length; i++) {
            System.out.print("Informe um número inteiro: ");
            vet1[i] = teclado.nextInt();
        }

        for (int i = 0; i < vet1.length - 1; i++) {
            if (vet1[i] > vet1[9]){
                System.out.print(vet1[i]+" ");
                soma += vet1[i];
                cont++;
            }
        }

        media = soma / cont;

        System.out.println();
        System.out.println("Média: "+media);

        teclado.close();
    }
}
