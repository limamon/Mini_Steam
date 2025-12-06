/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Negocio.Usuario;
import java.util.List;

/**
 *
 * @author Ramon
 */
public interface IUsuarioDAO {
    
    public void adicionar(Usuario usuario);
    public void remover(int id);
    public void alterar(Usuario usuario);
    public List<Usuario> listarTodos();
    public Usuario getById(int id);
    
    public Usuario autenticar(String email, String senha);
    
}
