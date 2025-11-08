/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;
import java.util.List;

/**
 *
 * @author EstudianteLIS
 */
public class VentaDTO {

    private String idVenta;
    private String fecha;
    private String clienteId;
    private String vendedorId;
    private double valorVenta;
    private List<String> mascotasIds; // ids de mascotas vendidas
    private List<String> accesorios; // tipos o ids de accesorios

    public VentaDTO(String idVenta, String fecha, String clienteId, String vendedorId,
            double valorVenta, List<String> mascotasIds, List<String> accesorios) {
        this.idVenta = idVenta;
        this.fecha = fecha;
        this.clienteId = clienteId;
        this.vendedorId = vendedorId;
        this.valorVenta = valorVenta;
        this.mascotasIds = mascotasIds;
        this.accesorios = accesorios;
    }

    public String getIdVenta() {
        return idVenta;
    }

    public String getFecha() {
        return fecha;
    }

    public String getClienteId() {
        return clienteId;
    }

    public String getVendedorId() {
        return vendedorId;
    }

    public double getValorVenta() {
        return valorVenta;
    }

    public List<String> getMascotasIds() {
        return mascotasIds;
    }

    public List<String> getAccesorios() {
        return accesorios;
    }

    public void setIdVenta(String idVenta) {
        this.idVenta = idVenta;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public void setVendedorId(String vendedorId) {
        this.vendedorId = vendedorId;
    }

    public void setValorVenta(double valorVenta) {
        this.valorVenta = valorVenta;
    }

    public void setMascotasIds(List<String> mascotasIds) {
        this.mascotasIds = mascotasIds;
    }

    public void setAccesorios(List<String> accesorios) {
        this.accesorios = accesorios;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VentaDTO{");
        sb.append("idVenta=").append(idVenta);
        sb.append(", fecha=").append(fecha);
        sb.append(", clienteId=").append(clienteId);
        sb.append(", vendedorId=").append(vendedorId);
        sb.append(", valorVenta=").append(valorVenta);
        sb.append(", mascotasIds=").append(mascotasIds);
        sb.append(", accesorios=").append(accesorios);
        sb.append('}');
        return sb.toString();
    }
    
    

}
