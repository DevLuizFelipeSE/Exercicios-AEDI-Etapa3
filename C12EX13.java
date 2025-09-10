package Etapa3;
import java.util.*;
public class C12EX13 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String[] nomes = new String[10];
        int[] posicao = new int[10];
        String pesquisa = "";

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Insira um nome: ");
            nomes[i] = teclado.nextLine();
            posicao[i] = i + 1;
        }

        do {
            System.out.println(":PESQUISA:");
            System.out.print("Insira um nome: ");
            pesquisa = teclado.nextLine();

            if (!pesquisa.equalsIgnoreCase("X")){

            }
        }while (!pesquisa.equalsIgnoreCase("X"));
    }
}
