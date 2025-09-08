package Etapa2;
import java.util.Scanner;
public class C08EX18 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num, times;

        System.out.print("Insira um número entre 1 e 9:");
        num = teclado.nextInt();

        for (int i=1; i<=9; i++){
            times = num * i;
            System.out.println(i+"x"+num+" = "+times);
        }

        teclado.close();
    }
}
