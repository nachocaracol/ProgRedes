package com.examen;



import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la coleccion de partidas cargadas desde el archivo CSV estandarizado.
 * Provee metodos para cargar, mostrar, analizar y guardar los datos.
 */
public class GestorPartidas {

    private ArrayList<Partida> partidas;

    /**
     * Crea un gestor vacio. Inicializa la lista de partidas.
     */
    public GestorPartidas() {
        this.partidas = new ArrayList<>();
    }

    /**
     * Carga los datos desde el archivo CSV estandarizado.
     * Lee cada linea, la parsea y crea objetos Partida.
     * La primera linea (encabezados) debe ignorarse.
     * <p>
     * Formato esperado: dd/MM ; 1 ; 0 ; 1 ; 4 ; 7 ; 5
     * <p>
     * Los errores deben registrarse en crash.log sin mostrar en consola.
     *
     * @param rutaCsv ruta del archivo CSV a cargar
     */
    public void cargar(String rutaCsv) {
        // COMPLETAR: leer archivo CSV, ignorar primera linea,
        // separar por " ; ", convertir tipos, crear Partida,
        // agregar a la lista
    	
    	try {

            BufferedReader br = new BufferedReader(new FileReader(rutaCsv));

            String linea = br.readLine();

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                Partida partida = new Partida(
                        datos[0],
                        Boolean.parseBoolean(datos[1]),
                        Boolean.parseBoolean(datos[2]),
                        Boolean.parseBoolean(datos[3]),
                        Integer.parseInt(datos[4]),
                        Integer.parseInt(datos[5]),
                        Integer.parseInt(datos[6])
                );

                partidas.add(partida);

            }

            br.close();

        } catch (Exception e) {

            LogManager.registrarError("Error al cargar partidas", e);

        }

    	
    }

    /**
     * Muestra todas las partidas cargadas en consola de forma ordenada.
     * Si no hay partidas, muestra un mensaje indicandolo.
     */
    public void mostrarTodos() {
        // COMPLETAR: mostrar datos en consola en formato tabular
    	
    	if (partidas.isEmpty()) {

            System.out.println("No hay partidas cargadas.");
            return;

        }

        System.out.printf("%-8s %-5s %-5s %-5s %-7s %-7s %-7s%n",
                "Fecha",
                "Win",
                "Torre",
                "FB",
                "Kills",
                "Deaths",
                "Assist");

        for (Partida p : partidas) {

        	System.out.printf("%-8s %-5d %-5d %-5d %-7d %-7d %-7d%n",
                    p.getFecha(),
                    p.isGano() ? 1 : 0,
                    p.isPrimerTorreta() ? 1 : 0,
                    p.isPrimeraSangre() ? 1 : 0,
                    p.getAsesinatos(),
                    p.getMuertes(),
                    p.getAsistencias());

        }
    	
    }

    /**
     * Analiza las partidas y determina en que mes hubo mas victorias.
     * La fecha tiene formato dd/MM (el mes esta despues de la barra).
     * <p>
     * En caso de empate, devuelve cualquiera de los meses.
     *
     * @return String con numero de mes (dos digitos, ej: "04").
     *         Si no hay partidas, retorna "SIN DATOS".
     */
    public String mesMasVictorias() {
        // COMPLETAR: contar victorias por mes, devolver el mes con mas
    	
    	if (partidas.isEmpty()) {
            return "SIN DATOS";
        }

        int[] meses = new int[13];

        for (Partida p : partidas) {

            if (p.isGano()) {

                String[] fecha = p.getFecha().split("/");

                int mes = Integer.parseInt(fecha[1]);

                meses[mes]++;

            }

        }

        int mayor = 0;
        int mes = 0;

        for (int i = 1; i < meses.length; i++) {

            if (meses[i] > mayor) {

                mayor = meses[i];
                mes = i;

            }

        }

        return String.format("%02d", mes);
    	
        //return "SIN DATOS";
    }

    /**
     * Guarda todas las partidas en el archivo CSV.
     * Primero escribe la linea de encabezados y luego cada partida.
     * Si el archivo ya existe, se sobrescribe.
     *
     * @param rutaCsv ruta del archivo CSV donde guardar
     */
    public void guardar(String rutaCsv) {
        // COMPLETAR: escribir encabezados y cada partida al archivo
    	
    	try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(rutaCsv));

            bw.write("date;hasWon;isFirstTower;isFirstBlood;kills;deaths;assists");
            bw.newLine();

            for (Partida p : partidas) {

                bw.write(
                        p.getFecha() + ";" +
                        p.isGano() + ";" +
                        p.isPrimerTorreta() + ";" +
                        p.isPrimeraSangre() + ";" +
                        p.getAsesinatos() + ";" +
                        p.getMuertes() + ";" +
                        p.getAsistencias()
                );

                bw.newLine();

            }

            bw.close();

        } catch (Exception e) {

            LogManager.registrarError("Error al guardar partidas", e);

        }
    	
    }

    /**
     * Elimina una partida de la lista segun el indice indicado.
     * Valida que el indice sea valido antes de eliminar.
     * Si el indice es invalido, muestra un mensaje de error.
     *
     * @param indice posicion de la partida a eliminar (base 0)
     */
    public void eliminar(int indice) {
        // COMPLETAR: validar indice, eliminar de la lista, mostrar mensaje
    	
    	if (indice >= 0 && indice < partidas.size()) {

            partidas.remove(indice);

            System.out.println("Partida eliminada.");

        } else {

            System.out.println("Indice invalido.");

        }
    	
    }

    /**
     * @return cantidad de partidas cargadas
     */
    public int cantidadPartidas() {
        return partidas.size();
    }

    /**
     * @return la lista interna de partidas
     */
    public List<Partida> getPartidas() {
        return partidas;
    }
}
