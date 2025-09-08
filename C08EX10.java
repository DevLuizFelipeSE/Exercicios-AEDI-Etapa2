package Etapa2;
import javax.swing.JOptionPane;
public class C08EX10 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        String qtdStr, nome, precoStr, insumoStr, nomeP = "";
        double media = 0, custo = 0, maiorP = 0, custoT = 0;

        qtdStr = JOptionPane.showInputDialog(null,
                "Insira a quantidade de insumos consumidos:",
                "",
                JOptionPane.QUESTION_MESSAGE);
        int qtd = Integer.valueOf(qtdStr);

        for (int i = 1; i <= qtd; i++){
            nome = JOptionPane.showInputDialog(null,
                    "Insira o nome do insumo:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);

            insumoStr = JOptionPane.showInputDialog(null,
                    "Insira a quantidade do insumo consumido:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int insumo = Integer.valueOf(insumoStr);

            precoStr = JOptionPane.showInputDialog(null,
                    "Insira o preco do insumo:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double preco = Double.valueOf(precoStr);

            custo = preco * insumo;
            custoT += custo;

            if (custo > maiorP){
            maiorP = custo;
            nomeP = nome;
            }
        }

        media = (float) custoT / qtd;

        JOptionPane.showMessageDialog(null,
                "Custo total: "+custoT+"\n\nMedia: "+media+"\n\nInsumo de maior custo parcial: "+nomeP+" - "+maiorP,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
