/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bussines;

import Dao.VendedorDAO;
import Model.VendedorDTO;
import impl.VendedorDAOFile;
import java.util.List;

/**
 *
 * @author Abraham
 */
public class VendedorNegocio {
        private VendedorDAO vendedorDAO = new VendedorDAOFile();
    
    public VendedorNegocio(){
    }

    public boolean almacenarVendedor(VendedorDTO vendedor) {
        //Validaciones de negocio y se ejecutarán los casos de uso de la aplicación
        if(consultarVendedor(vendedor.getIdentificacion()) == null){
            vendedorDAO.almacenarVendedor(vendedor);
            return true;
        }
        return false;
    }

    public List<VendedorDTO> listarVendedor() { 
        return vendedorDAO.listarVendedor();
    }
    
    public VendedorDTO consultarVendedor(String identificacion){
        return vendedorDAO.consultarVendedor(identificacion);
    }
    
    public boolean elimnarVendedor(String identificacion){
        if(consultarVendedor(identificacion) != null){
            vendedorDAO.elimnarVendedor(identificacion);
            return true;
        }
        return false;
    }
    
    public boolean actualizarVendedor(VendedorDTO vendedor){
        if(consultarVendedor(vendedor.getIdentificacion()) != null){
            return vendedorDAO.actualizarVendedor(vendedor);
        }
        return false;
    }
}
