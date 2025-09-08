package Etapa2;
import javax.swing.JOptionPane;
public class C08EX17 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double fX;
        for (int i=3; i<=12; i++){

            fX = Math.sqrt(( Math.pow(i, 2) - 3));

            JOptionPane.showMessageDialog(null,
                    String.format("%.4f", fX),
                    "",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
