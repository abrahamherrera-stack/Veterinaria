/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bussines;

import Dao.ClienteDAO;
import Model.ClienteDTO;
import impl.ClienteDAOFile;
import java.util.List;

/**
 *
 * @author Abraham
 */
public class ClienteNegocio {
    private ClienteDAO clienteDAO = new ClienteDAOFile();
    
    public ClienteNegocio(){
    }

    public boolean almacenarCliente(ClienteDTO cliente) {
        //Validaciones de negocio y se ejecutarán los casos de uso de la aplicación
        if(consultarCliente(cliente.getIdentificacion()) == null){
            clienteDAO.almacenarCliente(cliente);
            return true;
        }
        return false;
    }

    public List<ClienteDTO> listarCliente() { 
        return clienteDAO.listarCliente();
    }
    
    public ClienteDTO consultarCliente(String identificacion){
        return clienteDAO.consultarCliente(identificacion);
    }
    
    public boolean elimnarCliente(String identificacion){
        if(consultarCliente(identificacion) != null){
            clienteDAO.elimnarCliente(identificacion);
            return true;
        }
        return false;
    }
    
    public boolean actualizarCliente(ClienteDTO cliente){
        if(consultarCliente(cliente.getIdentificacion()) != null){
            return clienteDAO.actualizarCliente(cliente);
        }
        return false;
    }
}
