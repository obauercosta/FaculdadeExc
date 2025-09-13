package roteiro10.parte3;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class JanelaBorderLayout_v1 extends JFrame {
    private JPanel pnCabecalho, pnRodape, pnEsquerda, pnDireita, pnCentro;

    public JanelaBorderLayout_v1() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Janela BorderLayout v1");
        this.setLayout(new BorderLayout());
        iniciarComponentes();
        this.pack();
        this.setVisible(true);
    }

    public void iniciarComponentes() {
        pnCabecalho = new JPanel();
        pnRodape = new JPanel();
        pnEsquerda = new JPanel();
        pnDireita = new JPanel();
        pnCentro = new JPanel();

        pnCabecalho.setBackground(Color.RED);
        pnRodape.setBackground(Color.BLUE);
        pnEsquerda.setBackground(Color.YELLOW);
        pnDireita.setBackground(Color.GRAY);
        pnCentro.setBackground(Color.GREEN);

        this.add(pnCabecalho, BorderLayout.PAGE_START);
        this.add(pnRodape, BorderLayout.PAGE_END);
        this.add(pnEsquerda, BorderLayout.LINE_START);
        this.add(pnDireita, BorderLayout.LINE_END);
        this.add(pnCentro, BorderLayout.CENTER);
    }
}
