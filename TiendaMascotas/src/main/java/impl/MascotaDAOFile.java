/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package impl;

/**
 *
 * @author EstudianteLIS
 */
import java.util.List;
import java.util.Scanner;
import java.io.*;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import Dao.MascotaDAO;
import Model.DosisDTO;
import Model.MascotaDTO;
import Model.VacunaDTO;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MascotaDAOFile implements MascotaDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "mascotaDTO.txt";
    private static final String VACUNA_DELIM = ";";
    private static final String DOSIS_DELIM = ",";
    private static final String DOSIS_DATA_DELIM = "|";
    private static final String DOSIS_FECHA_CANT_DELIM = ":";
    private static final String DATE_FORMAT = "yyyy-MM-dd";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoMascota;

    public MascotaDAOFile() {
        archivoMascota = new File(FILE_NAME);
    }

    private String vacunasToString(List<VacunaDTO> vacunas) {
        if (vacunas == null || vacunas.isEmpty()) {
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vacunas.size(); i++) {
            VacunaDTO vacuna = vacunas.get(i);
            sb.append(vacuna.getTipo());
            sb.append(DOSIS_DATA_DELIM);
            List<DosisDTO> dosis = vacuna.getDosis();
            if (dosis != null && !dosis.isEmpty()) {
                for (int j = 0; j < dosis.size(); j++) {
                    DosisDTO d = dosis.get(j);
                    sb.append(sdf.format(d.getFecha()));
                    sb.append(DOSIS_FECHA_CANT_DELIM);
                    sb.append(d.getCantidad());
                    if (j < dosis.size() - 1) {
                        sb.append(DOSIS_DELIM);
                    }
                }
            }
            if (i < vacunas.size() - 1) {
                sb.append(VACUNA_DELIM);
            }
        }
        return sb.toString();
    }

    private List<VacunaDTO> stringToVacunas(String vacunasStr) {
        List<VacunaDTO> vacunas = new ArrayList<>();
        if (vacunasStr == null || vacunasStr.isEmpty()) {
            return vacunas;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);

        String[] arrVacunas = vacunasStr.split(VACUNA_DELIM);
        for (String vstr : arrVacunas) {
            String[] tipoYDosis = vstr.split("\\" + DOSIS_DATA_DELIM, 2);
            if (tipoYDosis.length == 0) {
                continue;
            }
            String tipo = tipoYDosis[0];
            List<DosisDTO> dosisList = new ArrayList<>();
            if (tipoYDosis.length == 2 && !tipoYDosis[1].isEmpty()) {
                String[] dosisArr = tipoYDosis[1].split(DOSIS_DELIM);
                for (String dstr : dosisArr) {
                    String[] fechaCant = dstr.split(DOSIS_FECHA_CANT_DELIM);
                    if (fechaCant.length == 2) {
                        try {
                            Date fecha = sdf.parse(fechaCant[0]);
                            DosisDTO d = new DosisDTO(fecha, Double.parseDouble(fechaCant[1]));
                            dosisList.add(d);
                        } catch (Exception e) {
                            continue;
                        }
                    }
                }
            }
            vacunas.add(new VacunaDTO(tipo, dosisList));
        }
        return vacunas;
    }

    @Override
    public boolean almacenarMascota(MascotaDTO mascota) {
        StringBuilder sb = new StringBuilder();
        sb.append(mascota.getNombre());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getRaza());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getEdad());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getTipo());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getId());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getPeso());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getFecha());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getLugarOrigen());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getGenero());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getPrecio());
        sb.append(DELIMITADOR_ARCHIVO);

        try {

            escritorArchivo = new FileWriter(archivoMascota, true);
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
    public MascotaDTO consultarMascota(String id) {
        String linea;
        System.out.println(">> consultarMascota llamado con id: \"" + id + "\" (len=" + (id == null ? 0 : id.length()) + ")");
        try {
            System.out.println(">> archivoMascota: " + archivoMascota.getAbsolutePath());
            lectorArchivo = new FileReader(archivoMascota);
            lectorBuffer = new BufferedReader(lectorArchivo);

            int lineaNum = 0;
            while ((linea = lectorBuffer.readLine()) != null) {
                lineaNum++;
                System.out.println("Linea " + lineaNum + ": [" + linea + "]");

                String[] parametros = linea.split(",");
                // protección por si la línea no tiene suficientes campos
                if (parametros.length < 5) {
                    System.out.println("  -> linea " + lineaNum + " inválida (campos=" + parametros.length + ")");
                    continue;
                }
                String idArchivo = parametros[4].trim();
                System.out.println("  -> idArchivo: \"" + idArchivo + "\" (len=" + idArchivo.length() + ")");

                // compara con trim() del id recibido
                if (idArchivo.equalsIgnoreCase(id == null ? "" : id.trim())) {
                    System.out.println("  -> COINCIDENCIA en linea " + lineaNum);
                    return new MascotaDTO(
                            parametros[0].trim(),
                            parametros[1].trim(),
                            Integer.parseInt(parametros[2].trim()),
                            parametros[3].trim(),
                            parametros[4].trim(),
                            Double.parseDouble(parametros[5].trim()),
                            parametros[6].trim(),
                            parametros[7].trim(),
                            parametros[8].trim().charAt(0),
                            Double.parseDouble(parametros[9].trim())
                    );
                } else {
                    System.out.println("  -> NO coincide (idArchivo vs idIngresado)");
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
        System.out.println(">> consultarMascota: no se encontró id " + id);
        return null;
    }

    @Override
    public List<MascotaDTO> listarMascotas() {
        archivoMascota = new File(FILE_NAME);
        String linea;
        List<MascotaDTO> mascotas = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoMascota);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) {
                String parametros[] = linea.split(",");
                mascotas.add(new MascotaDTO(parametros[0], parametros[1],
                        Integer.parseInt(parametros[2]), parametros[3], parametros[4], Double.parseDouble(parametros[5]), parametros[6], parametros[7], parametros[8].charAt(0), Double.parseDouble(parametros[9])));
            }
            return mascotas;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean venderMascota(String id) {
        File archivoOriginal = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");
        boolean encontrada = false;

        try (
                BufferedReader lector = new BufferedReader(new FileReader(archivoOriginal)); BufferedWriter escritor = new BufferedWriter(new FileWriter(archivoTemporal))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                // Dividir los datos por coma
                String[] partes = linea.split(",");
                if (partes.length > 4) { // Verifica que tenga suficientes columnas
                    String idArchivo = partes[4].trim(); // ID está en la quinta posición
                    if (idArchivo.equals(id)) {
                        System.out.println("Mascota vendida/eliminada: " + linea);
                        encontrada = true;
                        continue; // No escribas esta línea en el archivo temporal
                    }
                }
                // Si no coincide, la escribimos
                escritor.write(linea);
                escritor.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        // Reemplazar el archivo original solo si se eliminó algo
        if (encontrada) {
            if (archivoOriginal.delete()) {
                if (archivoTemporal.renameTo(archivoOriginal)) {
                    System.out.println("Archivo actualizado correctamente");
                } else {
                    System.err.println("No se pudo renombrar el archivo temporal");
                }
            } else {
                System.err.println("No se pudo eliminar el archivo original");
            }
            return true;
        } else {
            archivoTemporal.delete(); // No se encontró el id, limpiamos el temporal
            return false;
        }
    }

    @Override
    public boolean actualizarMascota(MascotaDTO mascota) {
        archivoMascota = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoMascota);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(mascota.getId())) {
                    lectorBuffer.close();
                    venderMascota(mascota.getId());
                    almacenarMascota(mascota);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
