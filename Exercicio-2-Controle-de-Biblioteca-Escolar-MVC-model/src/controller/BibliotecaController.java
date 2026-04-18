package controller;

import model.Aluno;
import model.Livro;
import service.EmprestimoService;

public class BibliotecaController {

    private EmprestimoService service = new EmprestimoService();

    public void emprestar(Aluno aluno, Livro livro) {
        service.emprestar(aluno, livro);
    }

    public void devolver() {
        service.devolver();
    }

    public void consultar() {
        service.consultarAbertos();
    }
}