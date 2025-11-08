/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author EstudianteLIS
 */
public class ConsultaDTO {
     private String idConsulta;
    private String idMascota;
    private String fecha;
    private String sintomas;
    private String tratamiento;

    public ConsultaDTO(String idConsulta, String idMascota, String fecha, String sintomas, String tratamiento) {
        this.idConsulta = idConsulta;
        this.idMascota = idMascota;
        this.fecha = fecha;
        this.sintomas = sintomas;
        this.tratamiento = tratamiento;
    }

    public String getIdConsulta() {
        return idConsulta;
    }

    public String getIdMascota() {
        return idMascota;
    }

    public String getFecha() {
        return fecha;
    }

    public String getSintomas() {
        return sintomas;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setIdConsulta(String idConsulta) {
        this.idConsulta = idConsulta;
    }

    public void setIdMascota(String idMascota) {
        this.idMascota = idMascota;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ConsultaDTO{");
        sb.append("idConsulta=").append(idConsulta);
        sb.append(", idMascota=").append(idMascota);
        sb.append(", fecha=").append(fecha);
        sb.append(", sintomas=").append(sintomas);
        sb.append(", tratamiento=").append(tratamiento);
        sb.append('}');
        return sb.toString();
    }
    
    


    
    
}
