package roteiro10.parte2;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class JanelaGridLayout extends JFrame {
    public JanelaGridLayout() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Janela GridLayout");
        this.setLayout(new GridLayout(2, 3));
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
