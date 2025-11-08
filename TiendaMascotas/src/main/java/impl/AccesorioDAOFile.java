/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package impl;

import Dao.AccesorioDAO;
import Model.AccesorioDTO;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Abraham
 */
public class AccesorioDAOFile implements AccesorioDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "accesorioDTO.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoAccesorio;

    public AccesorioDAOFile() {
        archivoAccesorio = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarAccesorio(AccesorioDTO accesorio) {
        StringBuilder sb = new StringBuilder();
        sb.append(accesorio.getTipo());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(accesorio.getPrecio());
        sb.append(DELIMITADOR_ARCHIVO);

        try {

            escritorArchivo = new FileWriter(archivoAccesorio, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);
            escritorBuffer.write(sb.toString());
            escritorBuffer.newLine();
            escritorBuffer.close();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error");
        }
        return false;
    }

    @Override
    public List<AccesorioDTO> listarAccesorio() {
        archivoAccesorio = new File(FILE_NAME);
        String linea;
        List<AccesorioDTO> accesorio = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoAccesorio);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) {
                String parametros[] = linea.split(",");
                accesorio.add(new AccesorioDTO(parametros[0].trim(), Double.parseDouble(parametros[1])));
            }
            return accesorio;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean eliminarAccesorio(String tipo) {
        File archivoTemporal = new File("temporal.txt");
        boolean eliminado = false;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivoAccesorio)); BufferedWriter escritor = new BufferedWriter(new FileWriter(archivoTemporal))) {

            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue; // saltar líneas vacías
                }
                String tipoLinea = linea.split(",")[0].trim();
                if (tipoLinea.equalsIgnoreCase(tipo)) {
                    eliminado = true; // no lo escribimos (eliminado)
                    continue;
                }
                escritor.write(linea);
                escritor.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al eliminar accesorio.");
            return false;
        }

        if (archivoAccesorio.delete()) {
            archivoTemporal.renameTo(archivoAccesorio);
        }

        return eliminado;
    }

    @Override
    public boolean actualizarAccesorio(AccesorioDTO accesorio) {
        archivoAccesorio = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoAccesorio);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(accesorio.getTipo())) {
                    lectorBuffer.close();
                    eliminarAccesorio(accesorio.getTipo());
                    almacenarAccesorio(accesorio);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

}
