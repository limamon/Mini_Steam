/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Negocio.Usuario;
// Importe sua fábrica de conexão aqui (se chamou de ConnectionFactory ou ConFactory)
import Persistencia.ConFactory;

/**
 *
 * @author Ramon
 */
public class UsuarioDAO implements IUsuarioDAO {
    private Connection connection;
    
    public UsuarioDAO() {
        // Certifique-se que o nome da classe bate com a que você criou (ConnectionFactory)
        this.connection = new ConFactory().getConnection();
    }
    
    @Override
    public void adicionar(Usuario usuario) {
        // O perfil será salvo como "DISTRIBUIDORA" ou "CLIENTE"
        String sql = "INSERT INTO usuario (nome, email, senha, perfil) VALUES (?, ?, ?, ?)";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getPerfil()); // Aqui entra a lógica da Distribuidora
            
            stmt.execute();
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar usuário: " + e.getMessage());
        }
    }

    @Override
    public Usuario autenticar(String email, String senha) {
        // Buscamos por email e senha
        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, senha);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Se achou, montamos o objeto Usuario para devolver para a Tela de Login
                Usuario usuarioLogado = new Usuario();
                usuarioLogado.setIdUsuario(rs.getInt("id_usuario"));
                usuarioLogado.setNome(rs.getString("nome"));
                usuarioLogado.setEmail(rs.getString("email"));
                usuarioLogado.setSenha(rs.getString("senha"));
                usuarioLogado.setPerfil(rs.getString("perfil")); // Importante: aqui virá "DISTRIBUIDORA" ou "CLIENTE"
                
                return usuarioLogado; // Retorna o usuário completo
            }
            
            stmt.close();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro na autenticação: " + e.getMessage());
        }
        
        return null; // Retorna nulo se login falhar
    }

    @Override
    public List<Usuario> listarTodos() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try {
            PreparedStatement stmt = this.connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setNome(rs.getString("nome"));
                u.setEmail(rs.getString("email"));
                u.setSenha(rs.getString("senha"));
                u.setPerfil(rs.getString("perfil"));

                listaUsuarios.add(u);
            }
            
            rs.close();
            stmt.close();
            return listaUsuarios;
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Métodos que podem ficar vazios por enquanto se não for usar agora
    @Override
    public void remover(int id) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void alterar(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public Usuario getById(int id) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
