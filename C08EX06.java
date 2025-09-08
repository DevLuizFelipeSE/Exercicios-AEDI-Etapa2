package Etapa2;
import javax.swing.JOptionPane;
public class C08EX06 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        String numStr;
        int soma = 0, divisiveis = 0;

        for (int i = 1; i <= 10; i++){
            numStr = JOptionPane.showInputDialog(null,
                    "Insira um número inteiro:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int num = Integer.valueOf(numStr);

            if (num % 2 == 0){
                JOptionPane.showMessageDialog(null,
                        "Número par",
                        "",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "Número ímpar",
                        "",
                        JOptionPane.INFORMATION_MESSAGE);
            }
            if (num % 4 == 0){
                soma += num;
            }
            if (num % 3 == 0){
                divisiveis++;
            }
        }

        JOptionPane.showMessageDialog(null,
                "A soma dos números divisiveis por 4 é ---->  "+soma+"\n\nA quantidade de números divisíveis por 3 ---->  "+divisiveis,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
