package SImulado;

import java.io.IOException;
import java.util.List;

public class SistemaAlunos {
    private RepositorioAlunos repositorio = new RepositorioAlunos();
    private static final String ARQUIVO = "alunos.dat";

    public void cadastrarAluno(String nome, int codigoMatricula, String turma) {
        Aluno aluno = new Aluno(nome, codigoMatricula, turma);
        repositorio.adicionar(aluno);
        salvar();
    }

    public List<Aluno> getListaAlunos() {
        return repositorio.listar();
    }

    public void adicionarNota(int indexAluno, double nota, int numeroProva, String descricao) {
        Aluno aluno = repositorio.listar().get(indexAluno);
        aluno.adicionarNota(new Nota(nota, numeroProva, descricao));
        salvar();
    }

    public double calcularMedia(int index) {
        return repositorio.listar().get(index).getMedia();
    }

    public void salvar() {
        try {
            repositorio.salvar(ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public void carregar() {
        try {
            repositorio.carregar(ARQUIVO);
        } catch (Exception e) {
            // arquivo ainda não existe: começa com a lista vazia
        }
    }
}