/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Bussines.AccesorioNegocio;
import Model.AccesorioDTO;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Abraham
 */
public class AccesorioControlador {

    AccesorioNegocio accesorioNegocio = new AccesorioNegocio();

    public void almacenarAccesorio(String tipo, double precio) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!tipo.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }

        if (precio < 0) {
            datosErroneos("El precio no puede ser negativo");
            return;
        } else if (tipo.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder almacenar una mascota, intentelo de nuevo.");
            return;
        } else {
            AccesorioDTO accesorio = new AccesorioDTO(tipo, precio);
            if (accesorioNegocio.almacenarAccesorio(accesorio) == true) {
                operacionExitosa("Se ha almacenado el accesorio");
            } else {
                if (JOptionPane.showConfirmDialog(null, "El accesorio ya se encuentra registrado, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Accesorio existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarAccesorio(tipo, precio);
                }
            }
            return;
        }
    }

    public void elimnarAccesorio(String tipo) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!tipo.matches("[a-zA-Z ]*")) {
            datosErroneos("El tipo solo puede tener letras");
            return;
        }

        if (accesorioNegocio.eliminarAccesorio(tipo)) {
            System.out.println("Id: " + tipo + tipo.length());
            operacionExitosa("Se ha eliminado el accesorio");
        } else {
            JOptionPane.showMessageDialog(null, "Ningun Accesorio coincide con el número de identificación ingresado",
                    "Accesorio no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarAccesorio(String tipo, double precio) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!tipo.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }

        if (String.valueOf(precio).matches("[0-9*]")) {
            datosErroneos("El precio solo puede contener numeros");
        } else if (tipo.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder almacenar una mascota, intentelo de nuevo.");
            return;
        } else {
            AccesorioDTO accesorio = new AccesorioDTO(tipo, precio);
            if (accesorioNegocio.almacenarAccesorio(accesorio) == true) {
                operacionExitosa("Se ha almacenado el accesorio");
            } else {
                if (JOptionPane.showConfirmDialog(null, "El accesorio ya se encuentra registrado, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Accesorio existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarAccesorio(tipo, precio);
                }
            }
            return;
        }
    }

    public DefaultTableModel listarAccesorios() {
        String[] columnas = {"Tipo", "Precio"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        List<AccesorioDTO> accesorios = accesorioNegocio.listarAccesorio();
        if (accesorios == null || accesorios.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay accesorios registrados.", "Información", JOptionPane.INFORMATION_MESSAGE);
            return modelo;
        }

        for (AccesorioDTO acc : accesorios) {
            modelo.addRow(new Object[]{acc.getTipo(), acc.getPrecio()});
        }
        return modelo;
    }

    public void operacionExitosa(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    public void datosErroneos(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }

    public ArrayList<AccesorioDTO> obtenerListaAccesorios() {
        return new ArrayList<>(accesorioNegocio.listarAccesorio());
    }

}
