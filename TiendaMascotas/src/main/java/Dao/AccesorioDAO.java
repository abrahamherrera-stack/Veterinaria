/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import Model.AccesorioDTO;
import java.util.List;

/**
 *
 * @author Abraham
 */
public interface AccesorioDAO {
    boolean almacenarAccesorio(AccesorioDTO accesorio);
    
    boolean eliminarAccesorio(String tipo);
    
    List<AccesorioDTO> listarAccesorio();
    
    boolean actualizarAccesorio(AccesorioDTO accesorio);
}
