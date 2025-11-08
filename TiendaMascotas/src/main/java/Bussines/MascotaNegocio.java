/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bussines;

/**
 *
 * @author EstudianteLIS
 */
import java.util.List;

import Model.MascotaDTO;
import impl.MascotaDAOFile;
import Dao.MascotaDAO;
import Model.DosisDTO;
import Model.VacunaDTO;
import java.util.ArrayList;
import java.util.Date;

public class MascotaNegocio {
     private MascotaDAO mascotaDAO = new MascotaDAOFile();
    
    public MascotaNegocio(){
        
    }

    public boolean almacenarMascota(MascotaDTO mascota) {
        //Validaciones de negocio y se ejecutarán los casos de uso de la aplicación
        if(consultarMascota(mascota.getId())== null){
            mascotaDAO.almacenarMascota(mascota);
            return true;
        }
        return false;
    }

    public List<MascotaDTO> listarMascota() { 
        return mascotaDAO.listarMascotas();
    }
    
    public MascotaDTO consultarMascota(String id){
        return mascotaDAO.consultarMascota(id);
    }
    
    public boolean venderMascota(String id){
        if(consultarMascota(id) != null){
            mascotaDAO.venderMascota(id);
            return true;
        }
        return false;
    }
    
    public boolean actualizarMascota(MascotaDTO mascota){
        if(consultarMascota(mascota.getId()) != null){
            return mascotaDAO.actualizarMascota(mascota);
        }
        return false;
    }
    
    public boolean agregarVacuna(String idMascota, String tipoVacuna, Date fecha, double cantidad) {
        MascotaDTO mascota = consultarMascota(idMascota);
        if (mascota == null) return false;

        List<VacunaDTO> vacunas = mascota.getVacuna();
        if (vacunas == null) {
            vacunas = new ArrayList<>();
            mascota.setVacuna(vacunas);
        }

        // Busca si ya existe la vacuna, si no la crea
        VacunaDTO vacuna = null;
        for (VacunaDTO v : vacunas) {
            if (v.getTipo().equalsIgnoreCase(tipoVacuna)) {
                vacuna = v;
                break;
            }
        }
        if (vacuna == null) {
            vacuna = new VacunaDTO(tipoVacuna, new ArrayList<>());
            vacunas.add(vacuna);
        }
        // Agrega la dosis
        vacuna.getDosis().add(new DosisDTO(fecha, cantidad));
        // Actualiza la mascota
        return mascotaDAO.actualizarMascota(mascota);
    }
}
