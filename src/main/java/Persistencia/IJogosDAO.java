/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Negocio.Jogos;
import java.util.List;

/**
 *
 * @author Ramon
 */
public interface IJogosDAO {
    
    public void adicionar(Jogos jogos);
    public void remover(int id);
    public void alterar(Jogos jogos);
    public List<Jogos> listarTodos();
    public Jogos getById(int id);
    
    public List<Jogos> buscarPorTitulo(String titulo);
    public List<Jogos> listarPorCliente(int idCliente);
    public List<Jogos> buscarPorClienteETitulo(int idCliente, String titulo);
    
    // --- NOVOS MÉTODOS PARA A TELA DE CADASTRO (DISTRIBUIDORA) ---
    public List<Jogos> listarPorDistribuidora(int idDistribuidora);
    public List<Jogos> buscarPorDistribuidoraETitulo(int idDistribuidora, String titulo);
    public List<Jogos> gerarRelatorioVendas(int idDistribuidora, String tituloBusca);
}
