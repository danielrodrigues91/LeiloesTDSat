
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {

    private JTable tblVendas;
    private JButton btnVoltar;
    private JLabel lblTitulo;

    public vendasVIEW() {

        setTitle("Sistema de Leilões - Vendas");
        setSize(560, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel painel = new JPanel();
        painel.setLayout(null);
        painel.setBackground(new Color(212, 215, 222));

        // Título
        lblTitulo = new JLabel("Lista de Produtos Vendidos");
        lblTitulo.setFont(new Font("Serif", Font.PLAIN, 22));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(20, 25, 500, 35);

        painel.add(lblTitulo);

        // Modelo da tabela
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        // Tabela
        tblVendas = new JTable(modelo);
        tblVendas.setRowHeight(22);
        tblVendas.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tblVendas);
        scroll.setBounds(35, 85, 475, 270);

        painel.add(scroll);

        // Separador
        JSeparator separador = new JSeparator();
        separador.setBounds(35, 380, 475, 10);

        painel.add(separador);

        // Botão Voltar
        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(390, 405, 120, 30);

        btnVoltar.addActionListener(e -> {
            new listagemVIEW().setVisible(true);
            dispose();
        });

        painel.add(btnVoltar);

        add(painel);

        listarVendas();
    }

    private void listarVendas() {

        ProdutosDAO dao = new ProdutosDAO();

        ArrayList<ProdutosDTO> lista =
            dao.listarProdutosVendidos();

        DefaultTableModel modelo =
            (DefaultTableModel) tblVendas.getModel();

        modelo.setRowCount(0);

        for (ProdutosDTO produto : lista) {

            modelo.addRow(new Object[]{
                produto.getId(),
                produto.getNome(),
                produto.getValor(),
                produto.getStatus()
            });
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new vendasVIEW().setVisible(true);
        });
    }
}
