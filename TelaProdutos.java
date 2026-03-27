import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TelaProdutos {
    public TelaProdutos() {
    JFrame tela = new JFrame("Produtos");
    JPanel painelCentral = new JPanel(new GridLayout(5,2,15,10));
    JPanel painelPrincipal = new JPanel(new GridBagLayout());

        JLabel lblId = new JLabel("Id");
        JLabel lblProduto = new JLabel("produto");
        JLabel lblValor = new JLabel("valor");
        JLabel lblCategoria = new JLabel("categoria");


        JTextField txtId = new JTextField(30);
        JTextField txtProduto = new JTextField(30);
        JTextField txtValor =  new JTextField(30);  
        JTextField txtCategoria = new JTextField(30); 

        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancel = new JButton("Cancelar");


        painelCentral.add(lblId);
        painelCentral.add(txtId);
        painelCentral.add(lblProduto);
        painelCentral.add(txtProduto);
        painelCentral.add(lblValor);
        painelCentral.add(txtValor);
        painelCentral.add(lblCategoria);
        painelCentral.add(txtCategoria);
        painelCentral.add(btnSalvar);
        painelCentral.add(btnCancel);

        JTextArea lstProdutos = new JTextArea(5,30);
        lstProdutos.setEditable(false);
        JScrollPane scroll = new JScrollPane(lstProdutos);
        JPanel painelConteudo = new JPanel(new BorderLayout(10,10));
        
        painelConteudo.add(painelCentral, BorderLayout.NORTH);
        painelConteudo.add(scroll, BorderLayout.CENTER);
        painelPrincipal.add(painelConteudo);
        


        tela.setLayout(new GridBagLayout());
        tela.add(painelPrincipal);
        

        tela.getContentPane().setBackground(Color.green);
        painelCentral.setBackground(Color.green);

        tela.setSize(400,400);
        
        tela.setLocationRelativeTo(null);
        tela.setVisible(true);
        btnSalvar.addActionListener(e -> salvar());

    }
}









