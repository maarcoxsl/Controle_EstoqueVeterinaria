import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class PersistenciaDados {
    private static final Path ARQUIVO = Path.of("produtos.csv");
    private final List<Produto> produtos = new ArrayList<>();

    public PersistenciaDados() throws IOException {
        carregar();
    }

    public void adicionar(Produto produto) throws IOException {
        produtos.add(produto);
        salvar();
    }

    public List<Produto> listar() {
        return List.copyOf(produtos);
    }

    private void carregar() throws IOException {
        if (!Files.exists(ARQUIVO)) return;

        List<String> linhas = Files.readAllLines(ARQUIVO, StandardCharsets.UTF_8);
        for (int i = 1; i < linhas.size(); i++) {
            if (!linhas.get(i).isBlank()) produtos.add(Produto.fromCsv(linhas.get(i)));
        }
    }

    private void salvar() throws IOException {
        List<String> linhas = new ArrayList<>();
        linhas.add("nome;quantidade;preco");
        for (Produto p : produtos) linhas.add(p.toCsv());
        Files.write(ARQUIVO, linhas, StandardCharsets.UTF_8);
    }
}
