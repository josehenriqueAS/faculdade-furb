package SImulado;

import java.io.*;
import java.util.ArrayList;

public class RepositorioAlunos {
    private ArrayList<Aluno> alunos = new ArrayList<>();
    

    public void adicionar(Aluno aluno){
        alunos.add(aluno);
    }

    public ArrayList<Aluno> listar(){
      return alunos;
    }

    public void salvar(String caminhoArquivo) throws IOException {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caminhoArquivo))) {
        oos.writeObject(alunos);
    }
}

@SuppressWarnings("unchecked")
public void carregar(String caminhoArquivo) throws IOException, ClassNotFoundException {
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(caminhoArquivo))) {
        alunos = (ArrayList<Aluno>) ois.readObject();
    }

    
 }
}
