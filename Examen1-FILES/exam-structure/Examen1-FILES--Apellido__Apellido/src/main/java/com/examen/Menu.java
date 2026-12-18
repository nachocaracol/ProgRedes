package com.examen;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Menu principal de la aplicacion.
 * Presenta opciones al usuario y ejecuta las acciones correspondientes.
 * <p>
 * NO se permite usar la clase Scanner. Se utiliza BufferedReader + InputStreamReader.
 * <p>
 * Opciones:
 * 1 - Mostrar todas las partidas
 * 2 - Eliminar 1 partida elegida por el usuario
 * 3 - Ver mes con mayor cantidad de victorias
 * 4 - Salir (guarda datos y cierra)
 */
public class Menu {

    private GestorPartidas gestor;
    private BufferedReader reader;

    /**
     * Crea el menu asociado a un gestor de partidas.
     * Inicializa el BufferedReader para leer desde la consola.
     *
     * @param gestor el gestor de partidas
     */
    public Menu(GestorPartidas gestor) {
        //gestor.cargar("juegos.csv")
    	
    	this.gestor = gestor;
        this.reader = new BufferedReader(new InputStreamReader(System.in));

        gestor.cargar("juegos.csv");
        
    }

    /**
     * Inicia el bucle principal del menu.
     * Muestra las opciones, solicita la eleccion al usuario y ejecuta la accion.
     * El bucle se repite hasta que el usuario elija la opcion 4 (Salir).
     */
    public void iniciar() {
        // COMPLETAR: bucle que muestre menu, lea opcion, ejecute accion
        // Usar Validador.leerNoVacio() para leer la opcion
        // Opcion 1: gestor.mostrarTodos()
        // Opcion 2: gestor.eliminar()
        // Opcion 3: mostrar resultado de gestor.mesMasVictorias()
        // Opcion 4: gestor.guardar("juegos.csv") y salir
    	
    	boolean salir = false;

        while (!salir) {

            try {

                System.out.println();
                System.out.println("\u001B[36m========================================");
                System.out.println("     HISTORIAL LEAGUE OF LEGENDS");
                System.out.println("========================================\u001B[0m");
                System.out.println("\u001B[32m1\u001B[0m - Mostrar historial");
                System.out.println("\u001B[32m2\u001B[0m - Eliminar partida");
                System.out.println("\u001B[32m3\u001B[0m - Mes con más victorias");
                System.out.println("\u001B[32m4\u001B[0m - Cantidad de partidas");
                System.out.println("\u001B[31m5\u001B[0m - Guardar y salir");
                System.out.print("Seleccione una opción: ");

                String opcion = reader.readLine();

                switch (opcion) {

                    case "1":

                        gestor.mostrarTodos();

                        break;

                    case "2":

                        System.out.print("Ingrese el índice de la partida: ");

                        int indice = Integer.parseInt(reader.readLine());

                        gestor.eliminar(indice);

                        break;

                    case "3":

                        System.out.println("Mes con más victorias: "
                                + gestor.mesMasVictorias());

                        break;

                    case "4":

                        System.out.println("Cantidad de partidas: "
                                + gestor.cantidadPartidas());

                        break;

                    case "5":

                        gestor.guardar("juegos.csv");

                        System.out.println("Datos guardados correctamente.");

                        salir = true;

                        break;

                    default:

                        System.out.println("Opción inválida.");

                        break;

                }

            } catch (Exception e) {

                LogManager.registrarError("Error en el menú", e);

            }

        }
    	
    }
}
