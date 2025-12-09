import javax.swing.*;

public class TelaProdutosNova extends JFrame {

    public TelaProdutosNova() {
        setTitle("Mercado Simples");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 150);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {

        JButton btnCadastrar = new JButton("Cadastrar Produto");
        JButton btnListar = new JButton("Listar Produtos");
        JButton btnComprar = new JButton("Comprar Produto");

        btnCadastrar.addActionListener(e -> cadastrarProduto());
        btnListar.addActionListener(e -> listarProdutos());
        btnComprar.addActionListener(e -> comprarProduto());

        JPanel painel = new JPanel();
        painel.add(btnCadastrar);
        painel.add(btnListar);
        painel.add(btnComprar);

        add(painel);
    }

    private void cadastrarProduto() {
        String nome = JOptionPane.showInputDialog(this, "Nome do produto:");
        if (nome == null || nome.isEmpty()) return;

        String precoTxt = JOptionPane.showInputDialog(this, "Preço do produto (ex: 4.99):");
        if (precoTxt == null || precoTxt.isEmpty()) return;

        String qtdTxt = JOptionPane.showInputDialog(this, "Quantidade:");
        if (qtdTxt == null || qtdTxt.isEmpty()) return;

        double preco;
        int quantidade;

        try {
            preco = Double.parseDouble(precoTxt.replace(",", "."));
            quantidade = Integer.parseInt(qtdTxt);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Valores inválidos.");
            return;
        }

        Produto p = new Produto(nome.trim(), preco, quantidade);
        DadosProdutos.salvarProduto(p);

        JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
    }

    private void listarProdutos() {
        DadosProdutos.carregarProdutos();

        if (DadosProdutos.produtos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum produto cadastrado!");
            return;
        }

        StringBuilder sb = new StringBuilder();

        for (Produto p : DadosProdutos.produtos) {
            sb.append("Produto: " + p.getNome())
              .append(" | Preço: " + p.getPreco())
              .append(" | Quantidade: " + p.getQuantidade())
              .append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void comprarProduto() {
        DadosProdutos.carregarProdutos();

        if (DadosProdutos.produtos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum produto cadastrado!");
            return;
        }

        String nome = JOptionPane.showInputDialog(this, "Nome do produto para comprar:");
        if (nome == null || nome.isEmpty()) return;

        for (Produto p : DadosProdutos.produtos) {
            if (p.getNome().equalsIgnoreCase(nome.trim())) {

                if (p.getQuantidade() <= 0) {
                    JOptionPane.showMessageDialog(this, "Produto sem estoque!");
                    return;
                }

                p.setQuantidade(p.getQuantidade() - 1);
                DadosProdutos.salvarTodos();

                JOptionPane.showMessageDialog(this, "Compra realizada!");
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Produto não encontrado.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaProdutosNova().setVisible(true);
        });
    }
}
