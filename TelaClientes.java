import java.awt.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TelaClientes {
    public TelaClientes() {
        JFrame tela = new JFrame("Clientes");
        JPanel painelCentral = new JPanel(new GridLayout(5,2,15,10));

        JLabel lblId = new JLabel("Id");
        JLabel lblNome = new JLabel("Nome");
        JLabel lblCpf = new JLabel("Cpf");
        JLabel lblEndereco = new JLabel("endereco");

        JTextField txtId = new JTextField(10);
        JTextField txtNome = new JTextField(10);
        JTextField txtCpf =  new JTextField(10);  
        JTextField txtEndereco = new JTextField(10);  
        
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancel = new JButton("Cancelar");

        painelCentral.add(lblId);
        painelCentral.add(txtId);
        painelCentral.add(lblNome);
        painelCentral.add(txtNome);
        painelCentral.add(lblCpf);
        painelCentral.add(txtCpf);
        painelCentral.add(lblEndereco);
        painelCentral.add(txtEndereco);
        painelCentral.add(btnSalvar);
        painelCentral.add(btnCancel);

        tela.setLayout(new GridBagLayout());
        tela.add(painelCentral);

        tela.getContentPane().setBackground(Color.green);
        painelCentral.setBackground(Color.green);

        tela.setSize(300,400);
        
        tela.setLocationRelativeTo(null);
        tela.setVisible(true);

  }
     
}
