package D_produto;

import java.awt.FlowLayout;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;

// A tela (ProdutoUi) conhece a persistência (Arquivos); Produto não importa javax.swing
// porque o negócio não depende da apresentação.
public class ProdutoUi extends JFrame {

    private ArrayList<Produto> produtos;

    private JTextField txtNome = new JTextField(10);
    private JTextField txtPreco = new JTextField(6);
    private JTextField txtQuantidade = new JTextField(4);
    private JCheckBox chkPromocao = new JCheckBox("Em promoção");
    private JButton btnAdicionar = new JButton("Adicionar");
    private JButton btnListar = new JButton("Listar");
    private JButton btnLimpar = new JButton("Limpar");
    private JLabel lblMensagem = new JLabel(" ");

    public ProdutoUi() {
        super("Produtos");
        try {
            produtos = Arquivos.carregarBinario("produtos.bin");
        } catch (IOException e) {
            produtos = new ArrayList<>();
        }

        setLayout(new FlowLayout());
        add(new JLabel("Nome:"));
        add(txtNome);
        add(new JLabel("Preço:"));
        add(txtPreco);
        add(new JLabel("Qtd:"));
        add(txtQuantidade);
        add(chkPromocao);
        add(btnAdicionar);
        add(btnListar);
        add(btnLimpar);
        add(lblMensagem);

        btnAdicionar.addActionListener(e -> adicionar());
        btnListar.addActionListener(e -> listar());
        btnLimpar.addActionListener(e -> limpar());

        setSize(450, 340);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void adicionar() {
        try {
            String nome = txtNome.getText();
            double preco = Double.parseDouble(txtPreco.getText());
            int quantidade = Integer.parseInt(txtQuantidade.getText());
            if (preco <= 0 || quantidade <= 0) {
                lblMensagem.setText("Preço e quantidade devem ser positivos");
                return;
            }
            Produto p = new Produto(nome, preco, quantidade, chkPromocao.isSelected());
            produtos.add(p);
            Arquivos.salvarBinario(produtos, "produtos.bin");
            lblMensagem.setText("Adicionado. Total: R$ " + String.format("%.2f", p.getTotal()));
        } catch (NumberFormatException e) {
            lblMensagem.setText("Preço ou quantidade inválidos");
        } catch (IOException e) {
            lblMensagem.setText("Erro ao salvar");
        }
    }

    private void listar() {
        String texto = "<html>";
        double soma = 0;
        for (Produto p : produtos) {
            texto += p + "<br>";
            soma += p.getTotal();
        }
        texto += "Soma geral: R$ " + String.format("%.2f", soma);
        lblMensagem.setText(texto + "</html>");
    }

    private void limpar() {
        txtNome.setText("");
        txtPreco.setText("");
        txtQuantidade.setText("");
        chkPromocao.setSelected(false);
    }

    public static void main(String[] args) {
        new ProdutoUi().setVisible(true);
    }
}
