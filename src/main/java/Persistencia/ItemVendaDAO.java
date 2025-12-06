/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Negocio.ItemVenda;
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
public class ItemVendaDAO implements IItemVendaDAO {
    private Connection connection;

    public ItemVendaDAO() {
        this.connection = new ConFactory().getConnection();
    }

    @Override
    public void adicionar(ItemVenda itemVenda) {
        String sql = "INSERT INTO item_venda (id_venda, id_jogo, preco_unitario) VALUES (?, ?, ?)";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, itemVenda.getIdVenda());
            stmt.setInt(2, itemVenda.getIdJogo());
            stmt.setDouble(3, itemVenda.getPrecoUnitario());
            
            stmt.execute();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar item da venda: " + e.getMessage());
        }
    }

    @Override
    public void remover(int id) {
        String sql = "DELETE FROM item_venda WHERE id_item = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover item: " + e.getMessage());
        }
    }

    @Override
    public void alterar(ItemVenda itemVenda) {
        // Geralmente não se altera histórico de venda, mas aqui está a implementação
        String sql = "UPDATE item_venda SET id_venda=?, id_jogo=?, preco_unitario=? WHERE id_item=?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, itemVenda.getIdVenda());
            stmt.setInt(2, itemVenda.getIdJogo());
            stmt.setDouble(3, itemVenda.getPrecoUnitario());
            stmt.setInt(4, itemVenda.getIdItem());
            
            stmt.execute();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar item: " + e.getMessage());
        }
    }

    @Override
    public List<ItemVenda> listarTodos() {
        List<ItemVenda> lista = new ArrayList<>();
        String sql = "SELECT * FROM item_venda";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ItemVenda iv = new ItemVenda();
                iv.setIdItem(rs.getInt("id_item"));
                iv.setIdVenda(rs.getInt("id_venda"));
                iv.setIdJogo(rs.getInt("id_jogo"));
                iv.setPrecoUnitario(rs.getDouble("preco_unitario"));
                lista.add(iv);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar itens: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public ItemVenda getById(int id) {
        // Implementação similar ao listarTodos, filtrando por ID
        throw new UnsupportedOperationException("Método getById ainda não implementado."); 
    }
}
