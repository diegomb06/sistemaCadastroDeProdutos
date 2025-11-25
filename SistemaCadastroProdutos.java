import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SistemaCadastroProdutos extends JFrame {
    private JTextField txtNome, txtPreco, txtQuantidade, txtCategoria;
    private JButton btnCadastrar, btnListar, btnLimpar, btnEditar, btnExcluir;
    private JTable tabelaProdutos;
    private DefaultTableModel modeloTabela;
    private JScrollPane scrollPane;
    
    public SistemaCadastroProdutos() {
        setTitle("Sistema de Cadastro de Produtos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Inicializar banco de dados
        DatabaseManager.criarTabela();
        
        criarComponentes();
        carregarProdutos();
    }
    
    private void criarComponentes() {
        // Painel de cadastro com GridBagLayout para melhor controle
        JPanel painelCadastro = new JPanel();
        painelCadastro.setLayout(new GridBagLayout());
        painelCadastro.setBorder(BorderFactory.createTitledBorder("Cadastro de Produtos"));
        painelCadastro.setBackground(new Color(240, 240, 240));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Linha 1: Nome
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setFont(new Font("Arial", Font.BOLD, 12));
        painelCadastro.add(lblNome, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtNome = new JTextField(20);
        painelCadastro.add(txtNome, gbc);
        
        // Linha 1: Preço
        gbc.gridx = 2; gbc.weightx = 0;
        JLabel lblPreco = new JLabel(" (R$):");
        lblPreco.setFont(new Font("Arial", Font.BOLD, 12));
        painelCadastro.add(lblPreco, gbc);
        gbc.gridx = 3; gbc.weightx = 0.5;
        txtPreco = new JTextField(10);
        painelCadastro.add(txtPreco, gbc);
        
        // Linha 2: Quantidade
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        JLabel lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setFont(new Font("Arial", Font.BOLD, 12));
        painelCadastro.add(lblQuantidade, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtQuantidade = new JTextField(20);
        painelCadastro.add(txtQuantidade, gbc);
        
        // Linha 2: Categoria
        gbc.gridx = 2; gbc.weightx = 0;
        JLabel lblCategoria = new JLabel("Categoria:");
        lblCategoria.setFont(new Font("Arial", Font.BOLD, 12));
        painelCadastro.add(lblCategoria, gbc);
        gbc.gridx = 3; gbc.weightx = 0.5;
        txtCategoria = new JTextField(10);
        painelCadastro.add(txtCategoria, gbc);
        
        // Painel de botões com barra de ferramentas
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        painelBotoes.setBackground(new Color(220, 220, 220));
        
        btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBackground(new Color(76, 175, 80));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setFocusPainted(false);
        
        btnListar = new JButton("Listar");
        btnListar.setBackground(new Color(33, 150, 243));
        btnListar.setForeground(Color.WHITE);
        btnListar.setFocusPainted(false);
        
        btnEditar = new JButton("Editar");
        btnEditar.setBackground(new Color(255, 152, 0));
        btnEditar.setForeground(Color.WHITE);
        btnEditar.setFocusPainted(false);
        
        btnExcluir = new JButton("Excluir");
        btnExcluir.setBackground(new Color(244, 67, 54));
        btnExcluir.setForeground(Color.WHITE);
        btnExcluir.setFocusPainted(false);
        
        btnLimpar = new JButton("Limpar");
        btnLimpar.setBackground(new Color(158, 158, 158));
        btnLimpar.setForeground(Color.WHITE);
        btnLimpar.setFocusPainted(false);
        
        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnListar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);
        
        // Configurar tabela com melhor aparência
        String[] colunas = {"ID", "Nome", "R$", "Quantidade", "Categoria"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaProdutos = new JTable(modeloTabela);
        tabelaProdutos.setRowHeight(25);
        tabelaProdutos.setFont(new Font("Arial", Font.PLAIN, 12));
        tabelaProdutos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabelaProdutos.getTableHeader().setBackground(new Color(63, 81, 181));
        tabelaProdutos.getTableHeader().setForeground(Color.WHITE);
        tabelaProdutos.setSelectionBackground(new Color(33, 150, 243));
        tabelaProdutos.setGridColor(new Color(200, 200, 200));
        
        scrollPane = new JScrollPane(tabelaProdutos);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Produtos Cadastrados"));
        
        // Adicionar eventos COM LAMBDA (sem ActionListener)
        adicionarEventos();
        
        // Layout principal
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBackground(Color.WHITE);
        add(painelCadastro, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }
    
    private void adicionarEventos() {
        // Usando lambda expressions - mais moderno e elimina os warnings
        btnCadastrar.addActionListener(e -> cadastrarProduto());
        btnListar.addActionListener(e -> carregarProdutos());
        btnLimpar.addActionListener(e -> limparCampos());
        btnEditar.addActionListener(e -> editarProduto());
        btnExcluir.addActionListener(e -> excluirProduto());
    }
    
    private void cadastrarProduto() {
        try {
            String nome = txtNome.getText();
            double preco = Double.parseDouble(txtPreco.getText());
            int quantidade = Integer.parseInt(txtQuantidade.getText());
            String categoria = txtCategoria.getText();
            
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome do produto é obrigatório!");
                return;
            }
            
            Produto produto = new Produto(nome, preco, quantidade, categoria);
            DatabaseManager.inserirProduto(produto);
            
            JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
            limparCampos();
            carregarProdutos();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço e quantidade devem ser números válidos!");
        }
    }
    
    private void carregarProdutos() {
        modeloTabela.setRowCount(0);
        
        List<Produto> produtos = DatabaseManager.listarProdutos();
        
        for (Produto produto : produtos) {
            Object[] row = {
                produto.getId(),
                produto.getNome(),
                String.format("R$ %.2f", produto.getPreco()),
                produto.getQuantidade(),
                produto.getCategoria()
            };
            modeloTabela.addRow(row);
        }
    }
    
    private void editarProduto() {
        int selectedRow = tabelaProdutos.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para editar!");
            return;
        }
        
        try {
            int id = (int) modeloTabela.getValueAt(selectedRow, 0);
            String nome = txtNome.getText();
            double preco = Double.parseDouble(txtPreco.getText());
            int quantidade = Integer.parseInt(txtQuantidade.getText());
            String categoria = txtCategoria.getText();
            
            Produto produto = new Produto(id, nome, preco, quantidade, categoria);
            DatabaseManager.atualizarProduto(produto);
            
            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
            carregarProdutos();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço e quantidade devem ser números válidos!");
        }
    }
    
    private void excluirProduto() {
        int selectedRow = tabelaProdutos.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para excluir!");
            return;
        }
        
        int id = (int) modeloTabela.getValueAt(selectedRow, 0);
        String nome = (String) modeloTabela.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir o produto: " + nome + "?",
            "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            DatabaseManager.excluirProduto(id);
            JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
            carregarProdutos();
        }
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtPreco.setText("");
        txtQuantidade.setText("");
        txtCategoria.setText("");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SistemaCadastroProdutos().setVisible(true);
        });
    }
}