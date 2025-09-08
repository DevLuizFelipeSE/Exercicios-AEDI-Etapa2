package Etapa2;
import java.util.Scanner;
public class C08EX21 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double altura, imc;
        String status;

        System.out.print("Insira sua altura: ");
        altura = teclado.nextDouble();

        for (int i=60; i<=100; i++){
            imc = i / (Math.pow(altura, 2));
            if (imc < 20){
                status = "Abaixo do Peso";
            } else if (imc <= 25){
                status = "Peso Ideal";
            } else {
                status = "Acima do Peso";
            }
            System.out.println("Peso: "+i+" | IMC: "+String.format("%.2f", imc)+" | Situação corpórea: "+status);
        }
        teclado.close();
    }
}
