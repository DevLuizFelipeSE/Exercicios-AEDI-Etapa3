package Etapa3;
import java.util.*;
public class C12EX24 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] times = new String[20];
        int[] pont = new int[20];

        for (int i = 0; i < times.length ; i++) {

            System.out.print("Insira o nome do grupo: ");
            times[i] = teclado.nextLine();

            System.out.print("Insira a pontuação do time: ");
            pont[i] = teclado.nextInt();

        }

        Arrays.sort(pont);



        teclado.close();

    }
}
