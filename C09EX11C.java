package Etapa2;

public class C09EX11C {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double num, den, serie=0;

        for (int aux=1; aux<=100; aux++) {
            num = (aux*2+1) * Math.sqrt(aux*4+1);
            den = Math.pow(5, aux);
            serie += num / den;
        }
        serie = Math.pow(serie,2);
        System.out.print("Valor da Série = "+serie);

    }
}
