package Etapa2;
import java.util.Scanner;
public class C10EX05 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String sex;
        double altura, peso, soma=0, media;
        int cont=0, contF=0, contM=0, contFP=0;

        do {
            System.out.print("Insira sua altura (em m): ");
            altura = teclado.nextDouble();

            if (altura != 0){

                System.out.print("Insira seu peso (em Kg): ");
                peso = teclado.nextDouble();
                teclado.nextLine();

                System.out.print("Insria seu sexo (M ou F): ");
                sex = teclado.nextLine();


                if (sex.equalsIgnoreCase("F")){
                    contF++;
                    if (peso < 60){
                        contFP++;
                    }
                }
                if (sex.equalsIgnoreCase("M")){
                    contM++;
                    soma += altura;
                }

                cont++;

            }
        }while (altura != 0);

        media = (float) soma / contM;

        System.out.println();
        System.out.println("total de pessoas pesquisadas: "+cont);
        System.out.println();
        System.out.println("Quantidade de mulheres: "+contF);
        System.out.println();
        System.out.println("Altura média dos homens: "+String.format("%.3f", media));
        System.out.println();
        System.out.println("Quantidade de mulheres com peso inferior a 60 kg: "+contFP);

        teclado.close();
    }
}
