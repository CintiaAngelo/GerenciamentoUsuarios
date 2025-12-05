package br.com.crud;
import br.com.crud.controller.UsuarioController;
import br.com.crud.dao.UsuarioDAO;
import br.com.crud.view.UsuarioView;

public class Main {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();
        UsuarioView view = new UsuarioView();
        UsuarioController controller = new UsuarioController(dao, view);

        controller.executar();
    }
}
