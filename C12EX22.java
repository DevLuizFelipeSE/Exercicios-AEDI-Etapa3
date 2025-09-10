package Etapa3;
import java.util.*;
public class C12EX22 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String[] placa = new String[100];
        String[] nome = new String[100];

        for (int i = 0; i < placa.length; i++) {
            System.out.print("Informe o número da placa: ");
            placa[i] = teclado.nextLine();
        }

        for (int i = 0; i < nome.length; i++) {
            System.out.println("Informe o nome do morador");
            nome[i] = teclado.nextLine();
        }

        System.out.println();


    }
}
