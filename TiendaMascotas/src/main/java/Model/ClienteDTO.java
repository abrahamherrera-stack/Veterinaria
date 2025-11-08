/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author EstudianteLIS
 */
public class ClienteDTO {
    private String identificacion;
    private String nombre;
    private String direccionContacto;
    private String numeroContacto;

    public ClienteDTO() {
    }

    public ClienteDTO(String identificacion, String nombre, String direccionContacto, String numeroContacto) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.direccionContacto = direccionContacto;
        this.numeroContacto = numeroContacto;
    }
    
    

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccionContacto() {
        return direccionContacto;
    }

    public String getNumeroContacto() {
        return numeroContacto;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDireccionContacto(String direccionContacto) {
        this.direccionContacto = direccionContacto;
    }

    public void setNumeroContacto(String numeroContacto) {
        this.numeroContacto = numeroContacto;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente{");
        sb.append("identificacion=").append(identificacion);
        sb.append(", nombre=").append(nombre);
        sb.append(", direccionContacto=").append(direccionContacto);
        sb.append(", numeroContacto=").append(numeroContacto);
        sb.append('}');
        return sb.toString();
    }
    
    
    
}
