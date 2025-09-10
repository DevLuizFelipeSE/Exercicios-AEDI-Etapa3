package Etapa3;
import java.util.*;
public class C13EX01 {

//    ALUNO = LUIZ FELIPE SCHUVARZ ELEUTÉRIO

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int x1, x2, y1, y2;

        System.out.print("Insira o valor de X1: ");
        x1 = teclado.nextInt();
        System.out.print("Insira o valor de y1: ");
        y1 = teclado.nextInt();
        System.out.print("Insira o valor de x2: ");
        x2 = teclado.nextInt();
        System.out.print("Insira o valor de y2: ");
        y2 = teclado.nextInt();

        System.out.println("A distância entre os pontos é: "+distancia(x1, x2, y1, y2));

        teclado.close();
    }

    static double distancia (int x1, int x2, int y1, int y2){
        double dist;
        dist = Math.sqrt(Math.pow((x1 - x2), 2) + Math.pow((y1 - y2), 2));
        return dist;
    }
}
