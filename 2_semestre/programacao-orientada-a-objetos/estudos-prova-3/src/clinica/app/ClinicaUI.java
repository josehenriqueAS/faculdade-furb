package clinica.app;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import clinica.app.negocio.Animal;
import clinica.app.negocio.Cachorro;
import clinica.app.negocio.Clinica;
import clinica.app.negocio.Gato;
import clinica.app.negocio.Persistencia;
import clinica.app.negocio.RegraNegocioException;

import java.awt.FlowLayout;
import java.io.IOException;

public class ClinicaUI extends JFrame {
    private Clinica clinica;
    private JTextField txtNome = new JTextField(10);
    private JTextField txtPeso = new JTextField(5);
    private JCheckBox chkGato = new JCheckBox("É gato?");
    private JButton btnCadastrar = new JButton("Cadastrar");
    private JButton btnRelatorio = new JButton("Relatório");
    private JLabel lbnMensagem = new JLabel("...");

    public ClinicaUI() {
        try {
            clinica = Persistencia.carregar("clinica.dat");
        } catch (Exception e) {
            clinica = new Clinica();
        }
        setTitle("Clinica");
        setLayout(new FlowLayout());

        add(txtNome);
        add(txtPeso);
        add(chkGato);
        add(btnCadastrar);
        add(btnRelatorio);
        add(lbnMensagem);

        btnCadastrar.addActionListener(e -> cadastrar());
        btnRelatorio.addActionListener(e -> mostrarRelatorio());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 200);

    }

    // métodos de ação
    private void mostrarRelatorio() {
        lbnMensagem.setText("<html>" + clinica.relatorioConsultas().replace("\n", "<br>") + "</html>");
    }

    private void cadastrar() {
        try {
            String nome = txtNome.getText();
            double peso = Double.parseDouble(txtPeso.getText());

            Animal animal;
            if (chkGato.isSelected()) {
                animal = new Gato(nome, peso);
            } else {
                animal = new Cachorro(nome, peso);
            }
            clinica.cadastrarAnimal(animal);
            Persistencia.salvar(clinica, "clinica.dat");
            lbnMensagem.setText("Cadastrado");

        } catch (RegraNegocioException e){
        lbnMensagem.setText(e.getMessage());
        } catch (NumberFormatException e){
            lbnMensagem.setText("Peso inválido");
        }catch(IOException e){
            lbnMensagem.setText("Erro ao salvar: " + e.getMessage());
        }

    }

    public static void main(String[] args) {
        new ClinicaUI().setVisible(true);
    }
}
