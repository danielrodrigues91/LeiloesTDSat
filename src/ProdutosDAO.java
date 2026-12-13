
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    public boolean cadastrarProduto(ProdutosDTO produto) {

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {

                prep.setString(1, produto.getNome());
                prep.setInt(2, produto.getValor());
                prep.setString(3, produto.getStatus());

                return prep.executeUpdate() > 0;
            }

        } catch (SQLException erro) {
            System.err.println(erro.getMessage());
            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        String sql = "SELECT * FROM produtos ORDER BY id";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return listagem;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql);
                 ResultSet resultset = prep.executeQuery()) {

                while (resultset.next()) {

                    ProdutosDTO produto = new ProdutosDTO();

                    produto.setId(resultset.getInt("id"));
                    produto.setNome(resultset.getString("nome"));
                    produto.setValor(resultset.getInt("valor"));
                    produto.setStatus(resultset.getString("status"));

                    listagem.add(produto);
                }
            }

        } catch (SQLException erro) {

            JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos: " + erro.getMessage());
        }

        return listagem;
    }
    
public boolean venderProduto(int id) {

    String sql = "UPDATE produtos SET status = 'Vendido' "
               + "WHERE id = ? AND status = 'A Venda'";

    try (Connection conn = new conectaDAO().connectDB()) {

        if (conn == null) {
            return false;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, id);

            return prep.executeUpdate() > 0;
        }

    } catch (SQLException erro) {

        JOptionPane.showMessageDialog(null,
            "Erro ao vender produto: " + erro.getMessage());

        return false;
    }
}

public ArrayList<ProdutosDTO> listarProdutosVendidos() {

    ArrayList<ProdutosDTO> vendidos = new ArrayList<>();

    String sql = "SELECT * FROM produtos WHERE status = 'Vendido' ORDER BY id";

    try (Connection conn = new conectaDAO().connectDB()) {

        if (conn == null) {
            return vendidos;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet resultset = prep.executeQuery()) {

            while (resultset.next()) {

                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));

                vendidos.add(produto);
            }
        }

    } catch (SQLException erro) {

        JOptionPane.showMessageDialog(null,
            "Erro ao listar vendas: " + erro.getMessage());
    }

    return vendidos;
}


}
