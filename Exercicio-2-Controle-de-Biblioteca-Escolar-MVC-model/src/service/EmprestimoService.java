package service;

import model.Aluno;
import model.Emprestimo;
import model.Livro;

import java.util.ArrayList;

public class EmprestimoService {

    private ArrayList<Emprestimo> lista = new ArrayList<>();

    public void emprestar(Aluno aluno, Livro livro) {

        if (livro.getQuantidade() <= 0) {
            System.out.println("Sem estoque.");
            return;
        }

        livro.diminuir();
        lista.add(new Emprestimo(aluno, livro));
    }

    public void devolver() {

        for (Emprestimo e : lista) {
            if (!e.isDevolvido()) {
                e.devolver();
                e.getLivro().aumentar();
                break;
            }
        }
    }

    public void consultarAbertos() {

        for (Emprestimo e : lista) {
            if (!e.isDevolvido()) {
                System.out.println(e.getLivro().getTitulo() + " - " + e.getAluno().getNome());
            }
        }
    }
}