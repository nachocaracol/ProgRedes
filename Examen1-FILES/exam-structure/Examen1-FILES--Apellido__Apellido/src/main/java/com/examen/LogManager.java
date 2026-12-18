package com.examen;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;

/**
 * Sistema de registro de errores que escribe en el archivo crash.log.
 * <p>
 * Ningun error debe mostrarse por consola, todos deben registrarse aqui.
 * Utiliza FileWriter y PrintWriter para escribir en el archivo.
 */
public class LogManager {

    /**
     * Inicializa el sistema de log.
     * Crea o verifica que el archivo crash.log existe y esta listo para escribir.
     * Este metodo debe llamarse una unica vez al iniciar el programa.
     */
    public static void inicializar() {
        // COMPLETAR: crear el archivo crash.log si no existe
    	
    	try {

            File archivo = new File("crash.log");

            if (!archivo.exists()) {
                archivo.createNewFile();
            }

        } catch (Exception e) {

        }
    	
    }

    /**
     * Registra un error en crash.log.
     * Escribe la fecha/hora, el mensaje de contexto y el stack trace de la excepcion.
     *
     * @param mensaje descripcion del contexto donde ocurrio el error
     * @param e       la excepcion capturada
     */
    public static void registrarError(String mensaje, Exception e) {
        // COMPLETAR: escribir mensaje y stack trace en crash.log
        // Usar FileWriter y PrintWriter
    	
    	try {

            FileWriter fw = new FileWriter("crash.log", true);

            PrintWriter pw = new PrintWriter(fw);

            pw.println("-------------------------------------");
            pw.println(LocalDateTime.now());
            pw.println("ERROR: " + mensaje);

            if (e != null) {
                e.printStackTrace(pw);
            }

            pw.close();
            fw.close();

        } catch (Exception ex) {

        }
    	
    }

    /**
     * Registra un mensaje informativo en crash.log.
     *
     * @param mensaje mensaje informativo a registrar
     */
    public static void registrarInfo(String mensaje) {
        // COMPLETAR: escribir mensaje informativo en crash.log
    	
    	try {

            FileWriter fw = new FileWriter("crash.log", true);

            PrintWriter pw = new PrintWriter(fw);

            pw.println("-------------------------------------");
            pw.println(LocalDateTime.now());
            pw.println("Info: " + mensaje);

            pw.close();
            fw.close();

        } catch (Exception e) {

        }
    	
    }
}