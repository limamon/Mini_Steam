/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Negocio.Venda;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ramon
 */
public class VendaDAO implements IVendaDAO {
    private Connection connection;

    public VendaDAO() {
        this.connection = new ConFactory().getConnection();
    }

    @Override
    public void adicionar(Venda venda) {
        String sql = "INSERT INTO venda (id_cliente, data_venda, valor_total) VALUES (?, ?, ?)";
        
        try {
            // AQUI É O SEGREDO: Pedimos para retornar a chave gerada (o ID)
            PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setInt(1, venda.getIdCliente());
            stmt.setDate(2, venda.getDataVenda()); // java.sql.Date
            stmt.setDouble(3, venda.getValorTotal());
            
            stmt.executeUpdate();
            
            // Recupera o ID que o banco acabou de criar
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int idGerado = rs.getInt(1);
                venda.setIdVenda(idGerado); // Atualiza o objeto com o ID real!
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar venda: " + e.getMessage());
        }
    }

    @Override
    public void remover(int id) {
        String sql = "DELETE FROM venda WHERE id_venda = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover venda: " + e.getMessage());
        }
    }

    @Override
    public void alterar(Venda venda) {
        String sql = "UPDATE venda SET id_cliente=?, data_venda=?, valor_total=? WHERE id_venda=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, venda.getIdCliente());
            stmt.setDate(2, venda.getDataVenda());
            stmt.setDouble(3, venda.getValorTotal());
            stmt.setInt(4, venda.getIdVenda());
            
            stmt.execute();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar venda: " + e.getMessage());
        }
    }

    @Override
    public List<Venda> listarTodos() {
        List<Venda> lista = new ArrayList<>();
        String sql = "SELECT * FROM venda";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Venda v = new Venda();
                v.setIdVenda(rs.getInt("id_venda"));
                v.setIdCliente(rs.getInt("id_cliente"));
                v.setDataVenda(rs.getDate("data_venda"));
                v.setValorTotal(rs.getDouble("valor_total"));
                lista.add(v);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar vendas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Venda getById(int id) {
        throw new UnsupportedOperationException("Método getById ainda não implementado.");
    }
}
