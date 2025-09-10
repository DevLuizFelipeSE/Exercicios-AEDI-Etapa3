package Etapa3;
import java.util.*;
public class C12EX12 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String[] nome = new String[5];
        int[] nota = new int[5];
        int maiorNota = 0;
        String nomeMaiorNota = "";

        for (int i = 0; i < nome.length; i++) {
            System.out.print("Informe o nome do aluno: ");
            nome[i] = teclado.nextLine();
            System.out.print("Informe a nota do aluno: ");
            nota[i] = teclado.nextInt();
            teclado.nextLine();

            if (i == 0 || nota[i] > maiorNota) {
            }
        }

        
        teclado.close();
    }
}
