/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package asignacion10;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * @author saidr
 */
public class asignacion10 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        try {
            // Crear la fábrica de EntityManager usando el nombre del persistence-unit
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("BibliotecaPU");

            System.out.println("✅ Conexión establecida correctamente con la base de datos 'biblioteca_db'.");
            System.out.println("✅ Las tablas deberían generarse automáticamente si las entidades están mapeadas correctamente.");

            // Cerrar la conexión
            emf.close();

        } catch (Exception e) {
            System.out.println("❌ Error al conectar o generar las tablas:");
            e.printStackTrace();
        }
    }
}

