/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import java.util.List;

/**
 *
 * @author Abraham
 */
import Model.MascotaDTO;

public interface MascotaDAO {
    public boolean almacenarMascota(MascotaDTO mascota);

    public MascotaDTO consultarMascota(String id);

    public List<MascotaDTO> listarMascotas();

    public boolean venderMascota(String id); //depende de la venta sin RESOLVER

    public boolean actualizarMascota(MascotaDTO mascota);
}
