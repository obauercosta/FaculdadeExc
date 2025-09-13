package roteiro10.parte2;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class JanelaBorderLayout extends JFrame {
    public JanelaBorderLayout() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Janela BorderLayout");
        this.setLayout(new BorderLayout());
        iniciarComponentes();
        this.pack();
        this.setVisible(true);
    }

    public void iniciarComponentes() {
        this.add(new JButton("Topo"), BorderLayout.PAGE_START);
        this.add(new JButton("Fundo"), BorderLayout.PAGE_END);
        this.add(new JButton("Esquerda"), BorderLayout.LINE_START);
        this.add(new JButton("Direita"), BorderLayout.LINE_END);
        this.add(new JButton("Centro"), BorderLayout.CENTER);
    }
}
