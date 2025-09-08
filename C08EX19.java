package Etapa2;
import java.util.Scanner;
public class C08EX19 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double num, somatorio = 0;
        for (int i=1; i<=100; i++){
            num = Math.pow(i, 2);
            System.out.println(String.format("%.0f", num));
            somatorio += num;
        }
        System.out.println(String.format("%.0f", somatorio));
        teclado.close();
    }
}
