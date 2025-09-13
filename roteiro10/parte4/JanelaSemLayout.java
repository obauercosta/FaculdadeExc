package roteiro10.parte4;

import java.awt.event.*;
import javax.swing.*;

public class JanelaSemLayout extends JFrame implements ActionListener {
    private JButton btn01, btn02, btn03, btn04, btn05, btn06;

    public JanelaSemLayout() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 500);
        this.setTitle("Janela Sem Layout com Evento");
        this.setLayout(null);
        iniciarComponentes();
        this.setVisible(true);
    }

    public void iniciarComponentes() {
        btn01 = new JButton("Botão 01");
        btn02 = new JButton("Botão 02");
        btn03 = new JButton("Botão 03");
        btn04 = new JButton("Botão 04");
        btn05 = new JButton("Botão 05");
        btn06 = new JButton("Botão 06");

        btn01.setBounds(20, 50, 90, 30);
        btn02.setBounds(130, 50, 90, 30);
        btn03.setBounds(30, 90, 90, 30);
        btn04.setBounds(140, 90, 90, 30);
        btn05.setBounds(40, 130, 90, 30);
        btn06.setBounds(150, 130, 90, 30);

        this.add(btn01);
        this.add(btn02);
        this.add(btn03);
        this.add(btn04);
        this.add(btn05);
        this.add(btn06);

        btn01.addActionListener(this);
        btn02.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        JButton b = (JButton) o;
        String nome = b.getText();
        System.out.println("O clique do mouse foi acionado por: " + nome + " da classe " + o.getClass());
    }
}
