/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Bussines.VendedorNegocio;
import Model.VendedorDTO;
import Vista.Consulta.TablaVendedor;
import javax.swing.JOptionPane;

/**
 *
 * @author Abraham
 */
public class VendedorControlador {

    VendedorNegocio vendedorNegocio = new VendedorNegocio();
    private TablaVendedor ventanaTablaVendedor;

    public void almacenarVendedor(String nombre, String identificacion, String genero) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }

        if (!identificacion.matches("[0-9]*")) {
            datosErroneos("El id solo puede contener numeros");
            return;
        }

        if (!(genero.equalsIgnoreCase("M") || genero.equalsIgnoreCase("F"))) {
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }

        if (nombre.equals("") || identificacion.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder almacenar una mascota, intentelo de nuevo.");
            return;
        } else {
            char generoChar = genero.charAt(0);
            VendedorDTO vendedor = new VendedorDTO(nombre, identificacion, generoChar);
            if (vendedorNegocio.almacenarVendedor(vendedor) == true) {
                operacionExitosa("Se ha almacenado el vendedor");
            } else {
                if (JOptionPane.showConfirmDialog(null, "El cliente ya se encuentra registrado, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Cliente existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarVendedor(nombre, identificacion, genero);
                }
            }
            return;
        }
    }

    public void consultarVendedor(String identificacion) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!identificacion.matches("[0-9]*")) {
            datosErroneos("la identificación debe ser un número sin puntos ni comas");
            return;
        }
        if (identificacion.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de ingresar una identificación.");
            return;
        }
        System.out.println("ID enviado desde GUI: [" + identificacion + "] len=" + identificacion.length());
        for (int i = 0; i < identificacion.length(); i++) {
            System.out.println(" char[" + i + "] = " + (int) identificacion.charAt(i));
        }
        VendedorDTO vendedor = vendedorNegocio.consultarVendedor(identificacion);
        if (vendedor == null) {
            operacionExitosa("El número de identificación ingresado no coincide con ninguna de las identificaciones registradas");
        } else {
            operacionExitosa("Datos personales:\n\n" + vendedor.toString());
        }
    }

    public void elimnarVendedor(String identificacion) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!identificacion.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (vendedorNegocio.elimnarVendedor(identificacion)) {
            System.out.println("Id: " + identificacion + identificacion.length());
            operacionExitosa("Se ha eliminado el vendedor");
        } else {
            JOptionPane.showMessageDialog(null, "Ningun vendedor coincide con el número de identificación ingresado",
                    "vendedor no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarVendedor(String nombre, String identificacion, String genero) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }
        if (!identificacion.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (!(genero.equalsIgnoreCase("M") || genero.equalsIgnoreCase("F"))) {
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }

        if (nombre.equals("") || identificacion.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder actualizar una mascota, intentelo de nuevo.");
            return;
        } else {
            char generoChar = genero.charAt(0);
            VendedorDTO vendedor = new VendedorDTO(nombre, identificacion, generoChar);
            if (vendedorNegocio.almacenarVendedor(vendedor) == true) {
                operacionExitosa("Se ha almacenado el vendedor");
            } else {
                if (JOptionPane.showConfirmDialog(null, "El cliente ya se encuentra registrado, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Cliente existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarVendedor(nombre, identificacion, genero);
                }
            }
            return;
        }
    }

    public void listarVendedor() {
        if (ventanaTablaVendedor == null) {
            ventanaTablaVendedor = new TablaVendedor();
            ventanaTablaVendedor.llenarTabla();
        }
        ventanaTablaVendedor.setVisible(true);
    }

    public void operacionExitosa(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    public void datosErroneos(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }

}
