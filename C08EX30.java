package Etapa2;
import java.util.Scanner;
public class C08EX30 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int x, n;
        double valor=0, s;

        System.out.print("Insira um número de X: ");
        x = teclado.nextInt();

        System.out.print("Insira o número de N: ");
        n = teclado.nextInt();

        for (int i=1; i<=n; i++){
            valor += Math.pow(x, i) / i;
        }
        s = Math.log(x) + valor;

        System.out.println("S = "+s);

        teclado.close();
    }
}
