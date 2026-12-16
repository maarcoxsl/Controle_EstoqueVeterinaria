import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;

public class Menu {
    void main() throws IOException {
        var entradaUsuario = new Scanner(System.in);
        var chamarApi = new ApiCep();
        gestor gestor = new gestor();
        System.out.print("==== Controle de estoque cliníca veterinária ====");
        System.out.print("Insira o seu nome");
        gestor.nomeGestor = entradaUsuario.nextLine();

        System.out.print("Insira a sua idade");
        gestor.idadeGestor = Integer.parseInt(entradaUsuario.nextLine());

        System.out.print("Insira o seu cargo");
        gestor.cargo = entradaUsuario.nextLine();

        System.out.print("Insira o codigo de acesso");
        String codigoAcesso = entradaUsuario.next();

        System.out.print("Insira o cep da loja");
        String cep;
        try {
            cep = chamarApi.GetCep(entradaUsuario.next());

        } catch (InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }


        if (!gestor.cargo.equals("estoquista") || gestor.idadeGestor <= 18 || gestor.idadeGestor >= 99) {
            System.out.println("Informação tente novamente");
        }
        if (!codigoAcesso.equals(gestor.cep)) {
            System.out.println("Cep incorreto tente novamente");
        }

        System.out.print("Digite qualquer comando para sair");
        //String comando = entradaUsuario.nextLine();

        System.out.print("Suas informações aqui em baixo");
        System.out.println("Nome: " + gestor.nomeGestor);
        System.out.println("Idade: " + gestor.idadeGestor);
        System.out.println("Cargo: " + gestor.cargo);
        System.out.println("Cep da loja: " + cep);

        System.out.println("Digite qualquer comando para entrar no estoque");
        String comando = entradaUsuario.nextLine();

        while (!comando.equals("Sair")) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("Sair - Encerrar");
            comando = entradaUsuario.nextLine();

            switch (comando) {
                case "1" -> cadastrarProduto();
                case "2" -> listarProdutos();
                case "Sair" -> System.out.println("Encerrando...");
                default -> System.out.println("Comando inválido");

            }
        }
    }
    void cadastrarProduto() {
        var entradaUsuario = new Scanner(System.in);
        System.out.println("Digite o nome do produto");
        String nome = entradaUsuario.nextLine();
        System.out.println("Digite a quantidade");
        String quantidade = entradaUsuario.nextLine();
        System.out.println("Digite o preço");
        String preco = entradaUsuario.nextLine();
    }
    void listarProdutos() throws IOException {
        PersistenciaDados persistencia = new PersistenciaDados();

        for (Produto p : persistencia.listar()) {
            System.out.println(p.nomeProduto() + " | Qtd: " + p.quantidade() + " | Preço: " + p.preco());
     }
    }
}


