package roteiro10.parte2;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class JanelaFlowLayout extends JFrame {
    public JanelaFlowLayout() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Janela FlowLayout");
        this.setLayout(new FlowLayout());
        iniciarComponentes();
        this.pack();
        this.setVisible(true);
    }

    public void iniciarComponentes() {
        for (int i = 1; i <= 6; i++) {
            this.add(new JButton("Botão 0" + i));
        }
    }
}
