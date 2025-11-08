/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package impl;

import Dao.VendedorDAO;
import Model.VendedorDTO;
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
public class VendedorDAOFile implements VendedorDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "vendedorDTO.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoVendedor;

    public VendedorDAOFile() {
        archivoVendedor = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarVendedor(VendedorDTO vendedor) {
        StringBuilder sb = new StringBuilder();
        sb.append(vendedor.getNombre());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(vendedor.getIdentificacion());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(vendedor.getGenero());
        sb.append(DELIMITADOR_ARCHIVO);

        try {

            escritorArchivo = new FileWriter(archivoVendedor, true);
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
    public VendedorDTO consultarVendedor(String identificacion) {
        String linea;

        try {
            lectorArchivo = new FileReader(archivoVendedor);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                String[] parametros = linea.split(",");

                if (parametros.length < 3) {
                    continue; // línea inválida
                }

                // ID está en la posición 1 (según el orden del archivo)
                String idArchivo = parametros[0].trim();

                System.out.println("Comparando " + idArchivo + " con " + identificacion);

                if (idArchivo.equalsIgnoreCase(identificacion.trim())) {

                    // cerramos buffers antes de retornar
                    lectorBuffer.close();
                    lectorArchivo.close();

                    return new VendedorDTO(
                            parametros[0].trim(),
                            parametros[1].trim(), 
                            parametros[2].trim().charAt(0) 
                    );
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (lectorBuffer != null) {
                    lectorBuffer.close();
                }
                if (lectorArchivo != null) {
                    lectorArchivo.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override
    public List<VendedorDTO> listarVendedor() {
        archivoVendedor = new File(FILE_NAME);
        String linea;
        List<VendedorDTO> vendedor = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoVendedor);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) {
                String parametros[] = linea.split(",");
                vendedor.add(new VendedorDTO(parametros[0].trim(), parametros[1].trim(),
                        parametros[2].trim().charAt(0)));
            }
            return vendedor;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean elimnarVendedor(String identificacion) {
        String linea;
        archivoVendedor = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoVendedor);
            lectorBuffer = new BufferedReader(lectorArchivo);

            escritorArchivo = new FileWriter(archivoTemporal, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(identificacion)) {
                    System.out.println("coincide");
                    escritorBuffer.write("");
                } else {
                    escritorBuffer.write(linea);
                    escritorBuffer.newLine();
                }
            }
            escritorBuffer.close();
            lectorBuffer.close();

            escritorBuffer = new BufferedWriter(new FileWriter(archivoVendedor));
            lectorBuffer = new BufferedReader(new FileReader(archivoTemporal));
            while ((linea = lectorBuffer.readLine()) != null) {
                escritorBuffer.write(linea);
                escritorBuffer.newLine();
            }
            escritorBuffer.close();
            lectorBuffer.close();
            System.out.println(archivoTemporal.delete());
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error");
            System.out.println(e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (null != lectorArchivo) {
                    lectorArchivo.close();
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error");
            }
        }
        return false;
    }

    @Override
    public boolean actualizarVendedor(VendedorDTO vendedor) {
        archivoVendedor = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoVendedor);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(vendedor.getIdentificacion())) {
                    lectorBuffer.close();
                    elimnarVendedor(vendedor.getIdentificacion());
                    almacenarVendedor(vendedor);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

}
