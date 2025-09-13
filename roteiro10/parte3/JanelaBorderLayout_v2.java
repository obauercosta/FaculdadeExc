package roteiro10.parte3;

import java.awt.*;
import javax.swing.*;

public class JanelaBorderLayout_v2 extends JFrame {
    private JPanel pnCabecalho, pnRodape, pnEsquerda, pnDireita, pnCentro;

    public JanelaBorderLayout_v2() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Janela BorderLayout v2");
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

        pnEsquerda.setBackground(Color.YELLOW);
        pnDireita.setBackground(Color.GRAY);

        iniciarCabecalho();
        iniciarCentro();
        iniciarRodape();

        this.add(pnCabecalho, BorderLayout.PAGE_START);
        this.add(pnRodape, BorderLayout.PAGE_END);
        this.add(pnEsquerda, BorderLayout.LINE_START);
        this.add(pnDireita, BorderLayout.LINE_END);
        this.add(pnCentro, BorderLayout.CENTER);
    }

    private void iniciarCabecalho() {
        pnCabecalho.setLayout(new FlowLayout(FlowLayout.LEFT));
        pnCabecalho.add(new JLabel("Curso"));
        pnCabecalho.add(new JTextField(10));
        pnCabecalho.add(new JLabel("Observações"));
        pnCabecalho.add(new JTextField(25));
    }

    private void iniciarCentro() {
        pnCentro.setLayout(new GridLayout(3, 2, 5, 5));
        pnCentro.setBackground(Color.GREEN);
        pnCentro.add(new JLabel("Matrícula"));
        pnCentro.add(new JTextField());
        pnCentro.add(new JLabel("Nome"));
        pnCentro.add(new JTextField());
        pnCentro.add(new JLabel("Idade"));
        pnCentro.add(new JTextField());
    }

    private void iniciarRodape() {
        pnRodape.setLayout(new FlowLayout(FlowLayout.RIGHT));
        pnRodape.setBackground(Color.BLUE);
        pnRodape.add(new JButton("Botão 04"));
        pnRodape.add(new JButton("Botão 05"));
    }
}
