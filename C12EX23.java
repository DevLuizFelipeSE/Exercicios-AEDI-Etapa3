package Etapa3;
import java.util.*;
public class C12EX23 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] var = new int[10];
        int[] var2 = new int[10];

        for (int i = 0; i < var.length ; i++) {
            System.out.print("Insira um valor: ");
            var[i] = teclado.nextInt();
            if (var[i] % 3 == 0){
                var2[i] = var[i];
            }
        }

        for (int i = 0; i < var2.length ; i++) {
            System.out.println(var2[i]);
        }

        teclado.close();
    }
}
