package Etapa2;
import java.util.Scanner;
public class C10EX06 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double a, b, c, x, y, r, distancia;

        System.out.print("Insira o valor A da reta: ");
        a = teclado.nextDouble();

        System.out.print("Insira o valor B da reta: ");
        b = teclado.nextDouble();

        System.out.print("Insira o valor C da reta: ");
        c = teclado.nextDouble();

        do {

            System.out.print("Insira o valor de X: ");
            x = teclado.nextDouble();

            System.out.print("Insira o valor de Y: ");
            y = teclado.nextDouble();

            r = (a * x) + (b * y) + c;

            distancia = (float) r / (Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2)));

            System.out.println(distancia);

            if (distancia == 0){
                break;
            }

        }while (distancia != 0);

        teclado.close();

    }
}
