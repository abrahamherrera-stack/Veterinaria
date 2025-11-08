/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author EstudianteLIS
 */
public class VendedorDTO {
    private String nombre;
    private String identificacion;
    private char genero;

    public VendedorDTO() {
    }

    public VendedorDTO(String nombre, String identificacion, char genero) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.genero = genero;
    }
    

    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public char getGenero() {
        return genero;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VendedorDTO{");
        sb.append("nombre=").append(nombre);
        sb.append(", identificacion=").append(identificacion);
        sb.append(", genero=").append(genero);
        sb.append('}');
        return sb.toString();
    }
    
    
    
}
