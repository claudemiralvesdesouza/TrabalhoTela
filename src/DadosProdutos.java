import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DadosProdutos {

    private static final String ARQUIVO = "produtos.txt";
    public static ArrayList<Produto> produtos = new ArrayList<>();

    // adiciona (append) um produto no arquivo
    public static void salvarProduto(Produto p) {
        try (FileWriter fw = new FileWriter(ARQUIVO, true)) {
            fw.write(p.getNome() + ";" + p.getPreco() + ";" + p.getQuantidade() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // carrega todos os produtos para a lista (limpa antes)
    public static void carregarProdutos() {
        produtos.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] parts = linha.split(";");
                if (parts.length == 3) {
                    try {
                        String nome = parts[0];
                        double preco = Double.parseDouble(parts[1]);
                        int qtd = Integer.parseInt(parts[2]);
                        produtos.add(new Produto(nome, preco, qtd));
                    } catch (NumberFormatException ex) {
                        // linha inválida — ignora
                    }
                }
            }
        } catch (IOException e) {
            // arquivo pode não existir ainda — tudo bem
        }
    }

    // sobrescreve o arquivo com a lista atual (usar quando alterar quantidades)
    public static void salvarTodos() {
        try (FileWriter fw = new FileWriter(ARQUIVO, false)) { // false = sobrescrever
            for (Produto p : produtos) {
                fw.write(p.getNome() + ";" + p.getPreco() + ";" + p.getQuantidade() + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
