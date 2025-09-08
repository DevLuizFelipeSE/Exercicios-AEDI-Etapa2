package Etapa2;
import javax.swing.JOptionPane;
public class C08EX11 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {


        String nome, idadeStr, salarioStr, nomeMS = "";
        int  sexo, estadoC, corOlhos, corCabelo, escolaridade;
        String[] buttonSex = {"Masculino", "Feminino"};
        String[] buttonEstC = {"Casado", "Solteiro", "Outro..."};
        String[] buttonCor = {"Azul", "Castanho", "Preto", "Outro"};
        String[] buttonCabelo = {"Loiro", "Preto", "Castanho", "Ruivo"};
        String[] buttonEsc = {"Analfabeto", "Esnsino Fundamental", "Ensino médio", "Ensino Superior"};
        int cont = 0;
        double maiorSa = 0, diferenca, menorSaH = 0, maiorSaH = 0;

        for (int i = 1; i <= 50; i++){


            nome = JOptionPane.showInputDialog(null,
                    "Insira seu nome:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);


            idadeStr = JOptionPane.showInputDialog(null,
                    "Insira sua idade:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int idade = Integer.valueOf(idadeStr);


            sexo = JOptionPane.showOptionDialog(null,
                    "Insira seu sexo:",
                    "",
            0,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    buttonSex,
                    "Masculino");


            estadoC = JOptionPane.showOptionDialog(null,
                    "Insira seu estado civil:",
                    "",
            0,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    buttonEstC,
                    "Casado");


            corOlhos = JOptionPane.showOptionDialog(null,
                    "Insira a cor dos seus olhos:",
                    "",
            0,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    buttonCor,
                    "Azul");


            corCabelo = JOptionPane.showOptionDialog(null,
                    "Insira a cor do seu cabelo:",
                    "",
            0,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    buttonCabelo,
                    "Loiro");


            salarioStr = JOptionPane.showInputDialog(null,
                    "Insira seu salário ( em R$ ):",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double salario = Double.valueOf(salarioStr);


            escolaridade = JOptionPane.showOptionDialog(null,
                    "Insira a sua escolaridade:",
                    "",
                    0,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    buttonEsc,
                    "Analfabeto");

            if (sexo == 1 && corCabelo == 0 && corOlhos == 0 && idade >= 18 && idade <= 25 && estadoC == 1 && salario > 10000 && escolaridade == 3){
                cont++;
            }

            if (salario >= maiorSa){
                maiorSa = salario;
                nomeMS = nome;
            }

            if (sexo == 0 && salario <= menorSaH){
                menorSaH = salario;
            }

            if (sexo == 0 && salario >= maiorSaH){
                maiorSaH = salario;
            }
        }

        diferenca = maiorSaH - menorSaH;

        JOptionPane.showMessageDialog(null,
                "Existe(m) "+cont+" mulher(es) loiras, de olhos azuis, com idade entre 18 e 25 anos, solteiras, salário maior que R$10.000,00 e curso superior completo;\n\nCom maior salário: "+
                        nomeMS+"  ===>  "+maiorSa+"\n\nDiferença entre maior e menor salário: "+diferenca,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
