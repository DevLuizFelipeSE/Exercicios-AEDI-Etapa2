package Etapa2;
import javax.swing.*;

public class C08EX09 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        String[] botoes = {"M", "F"};
        String nome, idadeStr, qtdPStr;
        int contM = 0, contF = 0, sexo = 0, idadeTM = 0, idadeTF = 0;
        double mediaM, mediaF;

        qtdPStr = JOptionPane.showInputDialog(null,
                "Insira a quantidade de pessoas:",
                "",
                JOptionPane.QUESTION_MESSAGE);
        int qtdP = Integer.valueOf(qtdPStr);

        for (int i = 1; i <= qtdP; i++){

            nome = JOptionPane.showInputDialog(null,
                    "Insira seu nome:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);

            sexo = JOptionPane.showOptionDialog(null,
                    "Insira seu sexo:",
                    "",
                    0,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    botoes,
                    "M");

             idadeStr = JOptionPane.showInputDialog(null,
                    "Insira usua idade:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int idade = Integer.valueOf(idadeStr);

            if (sexo == 0){
                contM++;
                idadeTM += idade;
            } else {
                contF++;
                idadeTF += idade;
            }

        }

        mediaM = (float) idadeTM / contM;
        mediaF = (float) idadeTF / contF;

        JOptionPane.showMessageDialog(null,
                "A média masculina é: "+mediaM+"\n\nA média feminina é: "+mediaF,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
