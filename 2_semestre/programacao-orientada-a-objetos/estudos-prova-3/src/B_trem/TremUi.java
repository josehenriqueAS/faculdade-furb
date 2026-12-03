package B_trem;

import java.awt.FlowLayout;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;

// A tela (TremUi) conhece a persistência (Arquivos); Trem não importa javax.swing
// porque o negócio não depende da interface.
public class TremUi extends JFrame {

    private ArrayList<Trem> trens;

    private JTextField txtLinha = new JTextField(8);
    private JTextField txtCapacidade = new JTextField(5);
    private JTextField txtPassageiros = new JTextField(5);
    private JButton btnAdicionar = new JButton("Adicionar");
    private JButton btnListar = new JButton("Listar");
    private JButton btnLimpar = new JButton("Limpar");
    private JLabel lblMensagem = new JLabel(" ");

    public TremUi() {
        super("Trens");
        try {
            trens = Arquivos.importarTexto("trens.txt");
        } catch (IOException e) {
            trens = new ArrayList<>();
        }

        setLayout(new FlowLayout());
        add(new JLabel("Linha:"));
        add(txtLinha);
        add(new JLabel("Capacidade:"));
        add(txtCapacidade);
        add(new JLabel("Passageiros:"));
        add(txtPassageiros);
        add(btnAdicionar);
        add(btnListar);
        add(btnLimpar);
        add(lblMensagem);

        btnAdicionar.addActionListener(e -> adicionar());
        btnListar.addActionListener(e -> listar());
        btnLimpar.addActionListener(e -> limpar());

        setSize(450, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void adicionar() {
        try {
            String linha = txtLinha.getText();
            int capacidade = Integer.parseInt(txtCapacidade.getText());
            int passageiros = Integer.parseInt(txtPassageiros.getText());
            if (capacidade <= 0 || passageiros > capacidade) {
                lblMensagem.setText("Passageiros acima da capacidade");
                return;
            }
            Trem t = new Trem(linha, capacidade, passageiros);
            trens.add(t);
            Arquivos.exportarTexto(trens, "trens.txt");
            Arquivos.registrarLog("trens.log", "Adicionado: " + linha);
            lblMensagem.setText("Adicionado. Ocupação: " + String.format("%.1f", t.getOcupacao()) + "%");
        } catch (NumberFormatException e) {
            lblMensagem.setText("Capacidade e passageiros devem ser inteiros");
        } catch (IOException e) {
            lblMensagem.setText("Erro ao salvar");
        }
    }

    private void listar() {
        String texto = "<html>";
        for (Trem t : trens) {
            texto += t + "<br>";
        }
        lblMensagem.setText(texto + "</html>");
    }

    private void limpar() {
        txtLinha.setText("");
        txtCapacidade.setText("");
        txtPassageiros.setText("");
    }

    public static void main(String[] args) {
        new TremUi().setVisible(true);
    }
}
