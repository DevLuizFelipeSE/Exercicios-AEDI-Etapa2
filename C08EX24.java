package Etapa2;

public class C08EX24 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double power, soma=0, funcao;

        for (int i=1; i<=99; i+=2){
            power = Math.pow(2, i);
            soma += power;
        }
        funcao = (1/3.0) * soma;

        System.out.println(funcao);

    }
}
