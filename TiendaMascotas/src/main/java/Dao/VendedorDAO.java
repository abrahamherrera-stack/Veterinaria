/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import Model.VendedorDTO;
import java.util.List;

/**
 *
 * @author Abraham
 */
public interface VendedorDAO {
    public boolean almacenarVendedor(VendedorDTO vendedor);

    public VendedorDTO consultarVendedor(String identificacion);

    public List<VendedorDTO> listarVendedor();

    public boolean elimnarVendedor(String identificacion); //depende de la venta sin RESOLVER

    public boolean actualizarVendedor(VendedorDTO vendedor);
}
