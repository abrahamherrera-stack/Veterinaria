/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author EstudianteLIS
 */
import Model.MascotaDTO;
import Bussines.MascotaNegocio;
import Vista.Mascota.TablaMascota;
import javax.swing.JOptionPane;

public class MascotaControlador {

    MascotaNegocio mascotaNegocio = new MascotaNegocio();
    private TablaMascota ventanaTablaMascota;

    public void almacenarMascota(String nombre, String raza, Integer edad, String tipo, String id, Double peso, String fecha, String lugarOrigen, String genero, Double precio) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }
        if ((!lugarOrigen.matches("[a-zA-Z ]*"))) {
            datosErroneos("El lugar de origen  sólo pueden contener letras");
            return;
        }
        if (!(genero.equalsIgnoreCase("M") || genero.equalsIgnoreCase("F"))) {
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }

        if (!id.matches("[0-9]*")) {
            datosErroneos("El id solo puede contener numeros");
            return;
        }

        if (nombre.equals("") || id.equals("") || raza.equals("") || fecha.equals("") || lugarOrigen.equals("") || tipo.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder almacenar una mascota, intentelo de nuevo.");
            return;
        } else {
            char generoChar = genero.charAt(0);
            MascotaDTO mascota = new MascotaDTO(nombre, raza, edad, tipo, id, peso, fecha, lugarOrigen, generoChar, precio);
            if (mascotaNegocio.almacenarMascota(mascota) == true) {
                operacionExitosa("Se ha almacenado la mascota");
            } else {
                if (JOptionPane.showConfirmDialog(null, "La mascota ya se encuentra registrada, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Mascota existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarMascota(nombre, raza, edad, tipo, id, peso, fecha, lugarOrigen, genero, precio);
                }
            }
            return;
        }
    }

    public void consultarMascota(String id) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }
        if (id.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de ingresar un id.");
            return;
        }
        System.out.println("ID enviado desde GUI: [" + id + "] len=" + id.length());
        for (int i = 0; i < id.length(); i++) {
            System.out.println(" char[" + i + "] = " + (int) id.charAt(i));
        }
        MascotaDTO mascota = mascotaNegocio.consultarMascota(id);
        if (mascota == null) {
            operacionExitosa("El número de id ingresado no coincide con ninguno de los id registrados");
        } else {
            operacionExitosa("Datos personales:\n\n" + mascota.toString());
        }
    }

    public void VenderMascota(String id) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (mascotaNegocio.venderMascota(id)) {
            System.out.println("Id: " + id +  id.length());
            operacionExitosa("Se ha eliminado la mascota");
        } else {
            JOptionPane.showMessageDialog(null, "Ningúna mascota coincide con el número de id ingresado",
                    "Mascota no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarMascota(String nombre, String raza, int edad, String tipo, String id, double peso, String fecha, String lugarOrigen, String genero, double precio) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }
        if (!(genero.equals("M") || genero.equals("F"))) {
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }
        if (nombre.equals("") || id.equals("") || raza.equals("") || fecha.equals("") || lugarOrigen.equals("") || tipo.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder actualizar una mascota, intentelo de nuevo.");
            return;
        } else {
            char generoChar = genero.charAt(0);
            MascotaDTO mascota = new MascotaDTO(nombre, raza, edad, tipo, id, peso, fecha, lugarOrigen, generoChar, precio);
            if (mascotaNegocio.actualizarMascota(mascota)) {
                operacionExitosa("Se ha actualizado la mascota");
            } else {
                JOptionPane.showMessageDialog(null, "No se ha podido actualizar la mascota\n"
                        + "Por favor verifique si la mascota se encuentra registrado");
            }
        }
    }

    public void listarMascota() {
        if (ventanaTablaMascota == null) {
        ventanaTablaMascota = new TablaMascota();
        ventanaTablaMascota.llenarTabla();
    }
    ventanaTablaMascota.setVisible(true);
    }

    public void operacionExitosa(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    public void datosErroneos(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }

}
