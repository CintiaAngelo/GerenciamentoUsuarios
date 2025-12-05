package br.com.crud.controller;
import br.com.crud.dao.UsuarioDAO;
import br.com.crud.view.UsuarioView;


public class UsuarioController {
    private final UsuarioDAO dao;
    private final UsuarioView view;

    public UsuarioController(UsuarioDAO dao, UsuarioView view) {
        this.dao = dao;
        this.view = view;
    }

    public void executar() {
        int opcao;
        do {
            opcao = view.menu();
            switch (opcao) {
                case 1:
                    dao.inserir(view.cadastroNovoUsuario());
                    break;
                case 2:
                    view.mostrarUsuarios(dao.listar());
                    break;
                case 3:
                    dao.atualizar(view.atualizarUsuario());
                    break;
                case 4:
                    dao.deletar(view.getIdParaDeletar());
                    break;
                case 0:
                    System.out.println("CRUD Finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
}
