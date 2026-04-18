package service;

import model.Livro;

public class LivroService {

    public Livro cadastrar(String titulo, String autor, int quantidade) {

        if (titulo.isEmpty() || quantidade < 0) {
            return null;
        }

        return new Livro(titulo, autor, quantidade);
    }
}