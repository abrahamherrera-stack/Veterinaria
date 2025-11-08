/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bussines;

import Dao.AccesorioDAO;
import Model.AccesorioDTO;
import Model.VendedorDTO;
import impl.AccesorioDAOFile;
import java.util.List;

/**
 *
 * @author Abraham
 */
public class AccesorioNegocio {
            private AccesorioDAO accesorioDAO = new AccesorioDAOFile();
    
    public AccesorioNegocio(){
    }

    public boolean almacenarAccesorio(AccesorioDTO accesorio) {
        //Validaciones de negocio y se ejecutarán los casos de uso de la aplicación
        if(accesorio.getTipo() == null){
            accesorioDAO.almacenarAccesorio(accesorio);
            return true;
        }
        return false;
    }

    public List<AccesorioDTO> listarAccesorio() { 
        return accesorioDAO.listarAccesorio();
    }
    
    public boolean eliminarAccesorio(String tipo){
        if(tipo != null){
            accesorioDAO.eliminarAccesorio(tipo);
            return true;
        }
        return false;
    }
    
    public boolean actualizarAccesorio(AccesorioDTO accesorio){
        if(accesorio.getTipo()!= null){
            return accesorioDAO.actualizarAccesorio(accesorio);
        }
        return false;
    }
}
