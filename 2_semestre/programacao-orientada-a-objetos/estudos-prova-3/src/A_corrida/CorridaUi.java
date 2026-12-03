package A_corrida;

import java.awt.FlowLayout;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;

// A tela (CorridaUi) conhece a persistência (Arquivos); Corrida não importa javax.swing
// porque a camada de negócio não pode depender da apresentação.
public class CorridaUi extends JFrame {

    private ArrayList<Corrida> corridas;

    private JTextField txtDescricao = new JTextField(12);
    private JTextField txtDistancia = new JTextField(5);
    private JTextField txtTempo = new JTextField(5);
    private JButton btnRegistrar = new JButton("Registrar");
    private JButton btnListar = new JButton("Listar");
    private JButton btnLimpar = new JButton("Limpar");
    private JLabel lblMensagem = new JLabel(" ");

    public CorridaUi() {
        super("Corridas");
        try {
            corridas = Arquivos.carregar("corridas.dat");
        } catch (Exception e) {
            corridas = new ArrayList<>();   // arquivo não existe ainda
        }

        setLayout(new FlowLayout());
        add(new JLabel("Descrição:"));
        add(txtDescricao);
        add(new JLabel("Distância (km):"));
        add(txtDistancia);
        add(new JLabel("Tempo (min):"));
        add(txtTempo);
        add(btnRegistrar);
        add(btnListar);
        add(btnLimpar);
        add(lblMensagem);

        btnRegistrar.addActionListener(e -> registrar());
        btnListar.addActionListener(e -> listar());
        btnLimpar.addActionListener(e -> limpar());

        setSize(450, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void registrar() {
        try {
            String descricao = txtDescricao.getText();
            double distancia = Double.parseDouble(txtDistancia.getText());
            double tempo = Double.parseDouble(txtTempo.getText());
            if (distancia <= 0) {
                lblMensagem.setText("Distância deve ser maior que zero");
                return;
            }
            Corrida c = new Corrida(descricao, distancia, tempo);
            corridas.add(c);
            Arquivos.salvar(corridas, "corridas.dat");
            lblMensagem.setText("Registrada. Pace: " + String.format("%.2f", c.getPace()) + " min/km");
        } catch (NumberFormatException e) {
            lblMensagem.setText("Distância e tempo devem ser números");
        } catch (IOException e) {
            lblMensagem.setText("Erro ao salvar");
        }
    }

    private void listar() {
        String texto = "<html>";
        for (Corrida c : corridas) {
            texto += c + "<br>";
        }
        lblMensagem.setText(texto + "</html>");
    }

    private void limpar() {
        txtDescricao.setText("");
        txtDistancia.setText("");
        txtTempo.setText("");
    }

    public static void main(String[] args) {
        new CorridaUi().setVisible(true);
    }
}
