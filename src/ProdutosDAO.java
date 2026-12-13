
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    public void cadastrarProduto(ProdutosDTO produto) {

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                throw new SQLException("Falha na conexão com o banco.");
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {

                prep.setString(1, produto.getNome());
                prep.setInt(2, produto.getValor());
                prep.setString(3, produto.getStatus());

                prep.executeUpdate();
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao cadastrar: " + erro.getMessage());
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

        return listagem;
    }
}
