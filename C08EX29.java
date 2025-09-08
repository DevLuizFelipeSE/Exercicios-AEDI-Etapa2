package Etapa2;
import java.util.Scanner;
public class C08EX29 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int x, y, times=1;

        System.out.print("Insira um número: ");
        x = teclado.nextInt();

        System.out.print("Insira outro número: ");
        y = teclado.nextInt();

        for (int i=1; i<=y; i++){
            times *= x;
        }

        System.out.println(times);

        teclado.close();
    }
}
