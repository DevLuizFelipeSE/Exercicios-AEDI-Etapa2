package Etapa2;
import java.util.Scanner;
public class C08EX22 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num, resDivisao;
        System.out.print("Insira um número inteiro: ");
        num = teclado.nextInt();

        for (int i=2; i<num; i++){
            resDivisao = num % i;
            if (resDivisao == 0){
                System.out.print("Não é ");
                break;
            }
        }

        System.out.println("Primo");
    }
}
