package br.com.crud.view;
import br.com.crud.model.Usuarios;
import java.util.List;
import java.util.Scanner;

public class UsuarioView {
    private final Scanner sc = new Scanner(System.in);

    public int menu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 - Inserir usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("3 - Atualizar usuário");
        System.out.println("4 - Deletar usuário");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return sc.nextInt();
    }

    public Usuarios cadastroNovoUsuario() {
        System.out.print("Digite o nome: ");
        sc.nextLine();
        String nome = sc.nextLine();
        return new Usuarios(nome);
    }

    public Usuarios atualizarUsuario() {
        System.out.print("Digite o ID do usuário para atualizar: ");
        int id = sc.nextInt();
        System.out.print("Novo nome: ");
        sc.nextLine();
        String nome = sc.nextLine();
        return new Usuarios(id, nome);
    }

    public int getIdParaDeletar() {
        System.out.print("Digite o ID para deletar: ");
        return sc.nextInt();
    }

    public void mostrarUsuarios(List<Usuarios> usuarios) {
        System.out.println("\n--- Lista de Usuários ---");
        for (Usuarios u : usuarios) {
            System.out.println(u);
        }
    }
}
