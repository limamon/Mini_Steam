/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Negocio.ItemVenda;
import java.util.List;

/**
 *
 * @author Ramon
 */
public interface IItemVendaDAO {
    
    public void adicionar(ItemVenda itemvenda);
    public void remover(int id);
    public void alterar(ItemVenda itemvenda);
    public List<ItemVenda> listarTodos();
    public ItemVenda getById(int id);
}
