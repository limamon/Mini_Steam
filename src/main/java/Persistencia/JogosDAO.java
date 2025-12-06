/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Negocio.Jogos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ramon
 */
public class JogosDAO implements IJogosDAO {
    private Connection connection;
    
    // Construtor que abre a conexão
    public JogosDAO() {
        this.connection = new ConFactory().getConnection();
    }

    @Override
    public void adicionar(Jogos jogo) {
        String sql = "INSERT INTO jogo (titulo, desenvolvedora, genero, preco, descricao, foto, id_distribuidora) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            stmt.setString(1, jogo.getTitulo());
            stmt.setString(2, jogo.getDesenvolvedora());
            stmt.setString(3, jogo.getGenero());
            stmt.setDouble(4, jogo.getPreco());
            stmt.setString(5, jogo.getDescricao());
            stmt.setString(6, jogo.getFoto());
            stmt.setInt(7, jogo.getIdDistribuidora());
            
            stmt.execute();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar jogo: " + e.getMessage());
        }
    }

    @Override
    public void remover(int id) {
        String sql = "DELETE FROM jogo WHERE id_jogo = ?";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            
            stmt.execute();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover jogo: " + e.getMessage());
        }
    }

    @Override
    public void alterar(Jogos jogo) {
        String sql = "UPDATE jogo SET titulo=?, desenvolvedora=?, genero=?, preco=?, descricao=?, foto=?, id_distribuidora=? " +
                     "WHERE id_jogo=?";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            stmt.setString(1, jogo.getTitulo());
            stmt.setString(2, jogo.getDesenvolvedora());
            stmt.setString(3, jogo.getGenero());
            stmt.setDouble(4, jogo.getPreco());
            stmt.setString(5, jogo.getDescricao());
            stmt.setString(6, jogo.getFoto());
            stmt.setInt(7, jogo.getIdDistribuidora());
            
            // O ID é o último parâmetro (WHERE id_jogo = ?)
            stmt.setInt(8, jogo.getIdJogo());
            
            stmt.execute();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar jogo: " + e.getMessage());
        }
    }

    @Override
    public List<Jogos> listarTodos() {
        List<Jogos> lista = new ArrayList<>();
        String sql = "SELECT * FROM jogo";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()) {
                Jogos j = montarObjeto(rs);
                lista.add(j);
            }
            
            rs.close();
            stmt.close();
            return lista;
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar jogos: " + e.getMessage());
        }
    }

    @Override
    public Jogos getById(int id) {
        String sql = "SELECT * FROM jogo WHERE id_jogo = ?";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            Jogos jogo = null;
            if(rs.next()) {
                jogo = montarObjeto(rs);
            }
            
            rs.close();
            stmt.close();
            return jogo;
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar jogo por ID: " + e.getMessage());
        }
    }
    
    // --- MÉTODO EXTRA NECESSÁRIO PARA SUA TELA DE BUSCA ---
    // Você vai precisar adicionar a assinatura dele na Interface IJogosDAO também!
    @Override
    public List<Jogos> buscarPorTitulo(String tituloParcial) {
        List<Jogos> lista = new ArrayList<>();
        // O LIKE com % permite buscar qualquer parte do nome
        String sql = "SELECT * FROM jogo WHERE titulo LIKE ?";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, "%" + tituloParcial + "%");
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()) {
                Jogos j = montarObjeto(rs);
                lista.add(j);
            }
            
            rs.close();
            stmt.close();
            return lista;
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar por título: " + e.getMessage());
        }
    }
    
    public List<Jogos> listarPorCliente(int idCliente) {
        List<Jogos> lista = new ArrayList<>();

        // O PULO DO GATO: Juntamos as tabelas para chegar no id_cliente da venda
        String sql = "SELECT j.* FROM jogo j " +
                     "INNER JOIN item_venda iv ON j.id_jogo = iv.id_jogo " +
                     "INNER JOIN venda v ON iv.id_venda = v.id_venda " +
                     "WHERE v.id_cliente = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, idCliente); // Substitui a ? pelo ID do João, por exemplo

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                Jogos j = montarObjeto(rs); // Reusa aquele método auxiliar que criamos
                lista.add(j);
            }

            rs.close();
            stmt.close();
            return lista;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar jogos do cliente: " + e.getMessage());
        }
    }
    
    public List<Jogos> buscarPorClienteETitulo(int idCliente, String tituloParcial) {
        List<Jogos> lista = new ArrayList<>();

        // O SQL agora tem duas condições no WHERE: o dono da venda AND o nome do jogo
        String sql = "SELECT j.* FROM jogo j " +
                     "INNER JOIN item_venda iv ON j.id_jogo = iv.id_jogo " +
                     "INNER JOIN venda v ON iv.id_venda = v.id_venda " +
                     "WHERE v.id_cliente = ? AND j.titulo LIKE ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, idCliente);
            stmt.setString(2, "%" + tituloParcial + "%"); // O % permite buscar partes do nome

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                Jogos j = montarObjeto(rs);
                lista.add(j);
            }

            rs.close();
            stmt.close();
            return lista;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar jogo do cliente por nome: " + e.getMessage());
        }
    }

    // Método auxiliar para evitar repetir código de preenchimento (boa prática)
    private Jogos montarObjeto(ResultSet rs) throws SQLException {
        Jogos jogo = new Jogos();
        jogo.setIdJogo(rs.getInt("id_jogo"));
        jogo.setTitulo(rs.getString("titulo"));
        jogo.setDesenvolvedora(rs.getString("desenvolvedora"));
        jogo.setGenero(rs.getString("genero"));
        jogo.setPreco(rs.getDouble("preco"));
        jogo.setDescricao(rs.getString("descricao"));
        jogo.setFoto(rs.getString("foto"));
        jogo.setIdDistribuidora(rs.getInt("id_distribuidora"));
        return jogo;
    }

    // 1. Lista todos os jogos que pertencem a uma distribuidora específica
    @Override
    public List<Jogos> listarPorDistribuidora(int idDistribuidora) {
        List<Jogos> lista = new ArrayList<>();
        
        // SQL ajustado para sua tabela 'jogo' e coluna 'id_distribuidora'
        String sql = "SELECT * FROM jogo WHERE id_distribuidora = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, idDistribuidora);

            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                // Reutilizamos o método auxiliar para preencher o jogo
                Jogos jogo = montarObjeto(rs);
                lista.add(jogo);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar jogos da distribuidora: " + e.getMessage());
        }
        
        return lista;
    }

    // 2. Busca jogos da distribuidora FILTRANDO por nome (para a barra de pesquisa)
    @Override
    public List<Jogos> buscarPorDistribuidoraETitulo(int idDistribuidora, String titulo) {
        List<Jogos> lista = new ArrayList<>();

        // Busca onde o dono é o usuário logado E o nome parece com o digitado
        String sql = "SELECT * FROM jogo WHERE id_distribuidora = ? AND titulo LIKE ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, idDistribuidora);
            stmt.setString(2, "%" + titulo + "%"); // O % permite buscar partes do nome

            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Jogos jogo = montarObjeto(rs);
                lista.add(jogo);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar jogos por título: " + e.getMessage());
        }
        
        return lista;
    }
    
    public List<Jogos> gerarRelatorioVendas(int idDistribuidora, String tituloBusca) {
        List<Jogos> lista = new ArrayList<>();

        // SQL: Seleciona dados do jogo + Contagem de itens + Soma dos preços vendidos
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT j.id_jogo, j.titulo, j.genero, ");
        sql.append("COUNT(iv.id_item) AS qtd, ");
        sql.append("COALESCE(SUM(iv.preco_unitario), 0) AS total "); // COALESCE troca NULL por 0
        sql.append("FROM jogo j ");
        sql.append("LEFT JOIN item_venda iv ON j.id_jogo = iv.id_jogo ");
        sql.append("WHERE j.id_distribuidora = ? ");

        // Se tiver busca por nome, adiciona o filtro
        if (tituloBusca != null && !tituloBusca.isEmpty()) {
            sql.append("AND j.titulo LIKE ? ");
        }

        // Agrupa para não misturar os cálculos
        sql.append("GROUP BY j.id_jogo, j.titulo, j.genero");

        try {
            PreparedStatement stmt = connection.prepareStatement(sql.toString());
            stmt.setInt(1, idDistribuidora);

            if (tituloBusca != null && !tituloBusca.isEmpty()) {
                stmt.setString(2, "%" + tituloBusca + "%");
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Jogos jogo = new Jogos();
                jogo.setIdJogo(rs.getInt("id_jogo"));
                jogo.setTitulo(rs.getString("titulo"));
                jogo.setGenero(rs.getString("genero"));

                // AQUI PREENCHEMOS OS DADOS DO RELATÓRIO
                jogo.setQuantidadeVendida(rs.getInt("qtd"));
                jogo.setTotalArrecadado(rs.getDouble("total"));

                lista.add(jogo);
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao gerar relatório: " + e.getMessage());
        }

        return lista;
    }
    
}
