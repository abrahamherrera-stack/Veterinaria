/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Bussines.ClienteNegocio;
import Model.ClienteDTO;
import Vista.Cliente.TablaCliente;
//import Vista.Cliente.TablaCliente;
import javax.swing.JOptionPane;

/**
 *
 * @author Abraham
 */
public class ClienteControlador {

    ClienteNegocio clienteNegocio = new ClienteNegocio();
    private TablaCliente ventanaTablaCliente;

    public void almacenarCliente(String identificacion, String nombre, String direccionContacto, String numeroContacto) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        String patron = "^(Calle|Carrera|Diagonal)\\s\\d{2}\\s#\\d{2}-\\d{2}\\s[a-zA-Z\\s]+$";
        if ((!nombre.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }

        if (!identificacion.matches("[0-9]*")) {
            datosErroneos("El id solo puede contener numeros");
            return;
        }
        if (!direccionContacto.matches(patron)){
            datosErroneos("La direccion no es valida");
        }

        if (nombre.equals("") || identificacion.equals("") || direccionContacto.equals("") || numeroContacto.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder almacenar una mascota, intentelo de nuevo.");
            return;
        } else {
            ClienteDTO cliente = new ClienteDTO(identificacion, nombre, direccionContacto, numeroContacto);
            if (clienteNegocio.almacenarCliente(cliente) == true) {
                operacionExitosa("Se ha almacenado el cliente");
            } else {
                if (JOptionPane.showConfirmDialog(null, "El cliente ya se encuentra registrado, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Cliente existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarCliente(identificacion, nombre, direccionContacto, numeroContacto);
                }
            }
            return;
        }
    }

    public void consultarCliente(String identificacion) {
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
        ClienteDTO cliente = clienteNegocio.consultarCliente(identificacion);
        if (cliente == null) {
            operacionExitosa("El número de identificación ingresado no coincide con ninguna de las identificaciones registradas");
        } else {
            operacionExitosa("Datos personales:\n\n" + cliente.toString());
        }
    }

    public void elimnarCliente(String identificacion) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!identificacion.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (clienteNegocio.elimnarCliente(identificacion)) {
            System.out.println("Id: " + identificacion + identificacion.length());
            operacionExitosa("Se ha eliminado el cliente");
        } else {
            JOptionPane.showMessageDialog(null, "Ningun cliente coincide con el número de identificación ingresado",
                    "Cliente no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarCliente(String identificacion, String nombre, String direccionContacto, String numeroContacto) {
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
        if (nombre.equals("") || identificacion.equals("") || direccionContacto.equals("") || numeroContacto.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder actualizar una mascota, intentelo de nuevo.");
            return;
        } else {
            ClienteDTO cliente = new ClienteDTO(identificacion, nombre, direccionContacto, numeroContacto);
            if (clienteNegocio.actualizarCliente(cliente)) {
                operacionExitosa("Se ha actualizado el cliente");
            } else {
                JOptionPane.showMessageDialog(null, "No se ha podido actualizar el cliente\n"
                        + "Por favor verifique si el cliente se encuentra registrado");
            }
        }
    }
    
      public void listarCliente() {
        if (ventanaTablaCliente == null) {
        ventanaTablaCliente = new TablaCliente();
        ventanaTablaCliente.llenarTabla();
    }
    ventanaTablaCliente.setVisible(true);
    }

    public void operacionExitosa(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    public void datosErroneos(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }

}
