package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author EstudianteLIS
 */
import java.util.Date;
import java.util.List;

public class MascotaDTO {
    private String nombre;
    private String raza;
    private int edad;
    private String tipo;
    private String id;
    private double peso;
    private String fecha;
    private String lugarOrigen;   
    private char genero;
    private double precio;
    private List<VacunaDTO> vacuna;
    private String estado;

    public MascotaDTO() {
        
    }

    public MascotaDTO(String nombre, String raza, int edad, String tipo, String id, double peso, String fecha, String lugarOrigen, char genero, double precio) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.tipo = tipo;
        this.id = id;
        this.peso = peso;
        this.fecha = fecha;
        this.lugarOrigen = lugarOrigen;
        this.genero = genero;
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    
    public List<VacunaDTO> getVacuna() {
        return vacuna;
    }

    public void setVacuna(List<VacunaDTO> vacuna) {
        this.vacuna = vacuna;
    }
    
    public String getNombre() {
        return nombre;
    }

    public String getRaza() {
        return raza;
    }

    public int getEdad() {
        return edad;
    }

    public String getTipo() {
        return tipo;
    }

    public String getId() {
        return id;
    }

    public double getPeso() {
        return peso;
    }

    public String getFecha() {
        return fecha;
    }

    public String getLugarOrigen() {
        return lugarOrigen;
    }

    public char getGenero() {
        return genero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setLugarOrigen(String lugarOrigen) {
        this.lugarOrigen = lugarOrigen;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Mascota{");
        sb.append("nombre=").append(nombre);
        sb.append(", raza=").append(raza);
        sb.append(", edad=").append(edad);
        sb.append(", tipo=").append(tipo);
        sb.append(", id=").append(id);
        sb.append(", peso=").append(peso);
        sb.append(", fecha=").append(fecha);
        sb.append(", lugarOrigen=").append(lugarOrigen);
        sb.append(", genero=").append(genero);
        sb.append(", precio=").append(precio);
        sb.append('}');
        return sb.toString();
    }
    
    
    
}
