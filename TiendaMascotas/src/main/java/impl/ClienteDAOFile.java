/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package impl;

import Dao.ClienteDAO;
import Model.ClienteDTO;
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
public class ClienteDAOFile implements ClienteDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "clienteDTO.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoCliente;

    public ClienteDAOFile() {
        archivoCliente = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarCliente(ClienteDTO cliente) {
        StringBuilder sb = new StringBuilder();
        sb.append(cliente.getIdentificacion());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getNombre());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getDireccionContacto());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getNumeroContacto());
        sb.append(DELIMITADOR_ARCHIVO);

        try {

            escritorArchivo = new FileWriter(archivoCliente, true);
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
    public ClienteDTO consultarCliente(String identificacion) {
        String linea;

        try {
            lectorArchivo = new FileReader(archivoCliente);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                String[] parametros = linea.split(",");

                // Validar que la línea tenga los 4 campos esperados
                if (parametros.length < 4) {
                    continue;
                }

                // El ID está en la primera posición del arreglo
                String idArchivo = parametros[0].trim();

                if (idArchivo.equalsIgnoreCase(identificacion.trim())) {
                    return new ClienteDTO(
                            parametros[0].trim(), 
                            parametros[1].trim(), 
                            parametros[2].trim(), 
                            parametros[3].trim()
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
    public List<ClienteDTO> listarCliente() {
        archivoCliente = new File(FILE_NAME);
        String linea;
        List<ClienteDTO> cliente = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoCliente);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) {
                String parametros[] = linea.split(",");
                cliente.add(new ClienteDTO(parametros[0].trim(), parametros[1].trim(),
                        parametros[2].trim(), parametros[3].trim()));
            }
            return cliente;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean elimnarCliente(String identificacion) {
        String linea;
        archivoCliente = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoCliente);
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

            escritorBuffer = new BufferedWriter(new FileWriter(archivoCliente));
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
    public boolean actualizarCliente(ClienteDTO cliente) {
        archivoCliente = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoCliente);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(cliente.getIdentificacion())) {
                    lectorBuffer.close();
                    elimnarCliente(cliente.getIdentificacion());
                    almacenarCliente(cliente);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
