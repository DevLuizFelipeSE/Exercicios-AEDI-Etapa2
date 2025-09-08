package Etapa2;
import java.util.Scanner;
public class C08EX20 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n;
        double num = 1 , soma = 0;
        System.out.print("Insira a quantidade de termos: ");
        n = teclado.nextInt();

        for (int i=1; i<=n; i++){
            System.out.println(String.format("%.0f", num));
            soma += num;
            num *= 2;
        }
        System.out.println();
        System.out.println("A soma dos "+n+" primeiros termos é:\n"+String.format("%.0f", soma));
        teclado.close();
    }
}
