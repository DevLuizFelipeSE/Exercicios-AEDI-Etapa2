package Etapa2;
import javax.swing.JOptionPane;
public class C08EX01 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

//        Cria as variáveis
        String raioStr;
        double area;


//        Cria o sistema de repetição
        for (int aux = 1; aux <= 10; aux++){
            //        Solicita ao usuário os valores das variáveis
            raioStr = JOptionPane.showInputDialog(null,
                    "Insira o raio",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double raio = Double.valueOf(raioStr);

//            Calcula a área
            area = 3.1416 * Math.pow(raio, 2);

//            Imprime o resultado
            JOptionPane.showMessageDialog(null,
                    "O valor da área é "+area,
                    "",
                    JOptionPane.INFORMATION_MESSAGE);
        }

    }
}
