/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Negocio.Venda;
import java.util.List;

/**
 *
 * @author Ramon
 */
public interface IVendaDAO {
    
    public void adicionar(Venda venda);
    public void remover(int id);
    public void alterar(Venda venda);
    public List<Venda> listarTodos();
    public Venda getById(int id);
}
