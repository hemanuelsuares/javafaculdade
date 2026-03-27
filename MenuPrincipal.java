import java.awt.*;
import javax.swing.*;

public class MenuPrincipal {
    public static void main(String[] args) {
        JFrame tela = new JFrame("Sistema");

        JButton btnProdutos = new JButton("produto");
        JButton btnClientes = new JButton("clientes");
        JButton btnVendas = new JButton("Vendas");

        JPanel painelBotoes = new JPanel(new GridLayout(3,1,15,10));

        painelBotoes.add(btnProdutos);
        painelBotoes.add(btnClientes);
        painelBotoes.add(btnVendas);

        tela.setLayout(new GridBagLayout());
        tela.add(painelBotoes);

        tela.getContentPane().setBackground(Color.GRAY);
        painelBotoes.setBackground(Color.GRAY);

        tela.setSize(300,200);
         tela.setLocationRelativeTo(null);
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setVisible(true);

        btnProdutos.addActionListener(e -> new TelaProdutos());
        btnClientes.addActionListener(e -> new TelaClientes());
        btnVendas.addActionListener(e -> new TelaVendas());

      }
    }