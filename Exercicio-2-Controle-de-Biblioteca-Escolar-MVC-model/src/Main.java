import controller.BibliotecaController;
import model.Aluno;
import model.Livro;
import service.LivroService;

public class Main {

    public static void main(String[] args) {

        LivroService livroService = new LivroService();
        BibliotecaController controller = new BibliotecaController();

        Livro l1 = livroService.cadastrar("Java Básico", "Carlos", 2);
        Aluno a1 = new Aluno("João");

        controller.emprestar(a1, l1);
        controller.consultar();

        controller.devolver();
    }
}