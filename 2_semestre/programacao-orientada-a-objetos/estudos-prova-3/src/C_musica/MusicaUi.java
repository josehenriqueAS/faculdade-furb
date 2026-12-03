package C_musica;

import java.awt.FlowLayout;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;

// A tela (MusicaUi) conhece a persistência (Arquivos); Musica não importa javax.swing
// porque o negócio não pode depender da interface gráfica.
public class MusicaUi extends JFrame {

    private ArrayList<Musica> musicas;

    private JTextField txtTitulo = new JTextField(12);
    private JTextField txtMinutos = new JTextField(5);
    private JCheckBox chkFavorita = new JCheckBox("Favorita");
    private JButton btnAdicionar = new JButton("Adicionar");
    private JButton btnListar = new JButton("Listar");
    private JButton btnLimpar = new JButton("Limpar");
    private JLabel lblMensagem = new JLabel(" ");

    public MusicaUi() {
        super("Sonora");
        try {
            musicas = Arquivos.carregar("musicas.dat");
        } catch (Exception e) {
            musicas = new ArrayList<>();
        }

        setLayout(new FlowLayout());
        add(new JLabel("Título:"));
        add(txtTitulo);
        add(new JLabel("Minutos:"));
        add(txtMinutos);
        add(chkFavorita);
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
            String titulo = txtTitulo.getText();
            double minutos = Double.parseDouble(txtMinutos.getText());
            musicas.add(new Musica(titulo, minutos, chkFavorita.isSelected()));
            Arquivos.salvar(musicas, "musicas.dat");
            lblMensagem.setText("Adicionada");
        } catch (NumberFormatException e) {
            lblMensagem.setText("Minutos inválidos");
        } catch (IOException e) {
            lblMensagem.setText("Erro ao salvar");
        }
    }

    private void listar() {
        String texto = "<html>";
        for (Musica m : musicas) {
            texto += m + "<br>";
        }
        lblMensagem.setText(texto + "</html>");
    }

    private void limpar() {
        txtTitulo.setText("");
        txtMinutos.setText("");
        chkFavorita.setSelected(false);
    }

    public static void main(String[] args) {
        new MusicaUi().setVisible(true);
    }
}
