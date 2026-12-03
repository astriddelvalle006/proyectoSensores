
import java.io.IOException;
import java.io.File;

public class App {
    public static void main(String[] args) {

        System.out.println("Carpeta desde donde se ejecuta:");
    System.out.println(new File(".").getAbsolutePath());

    System.out.println("¿Existe el TXT de temperatura?");
    System.out.println(new File("src/LecturasSensorTemp.txt").exists());

        System.out.println("Temperatura: " +
    new java.io.File("src/LecturasSensorTemp.txt").exists());

    System.out.println("Gas: " +
    new java.io.File("src/LecturasSensorGas.txt").exists());

    System.out.println("Particulas: " +
    new java.io.File("src/LecturasSensorParticulas.txt").exists());




        try {
            // Crear los manejadores de archivos
           ManejarArchivos archivoTemp =
        new ManejarArchivos("src/LecturasSensorTemp.txt") {};

            ManejarArchivos archivoGas =
         new ManejarArchivos("src/LecturasSensorGas.txt") {};

        ManejarArchivos archivoParticulas =
        new ManejarArchivos("src/LecturasSensorParticulas.txt") {};

            // Crear los sensores
            SensorTemperatura temperatura =
                new SensorTemperatura("T01", "Laboratorio", archivoTemp);

            SensorGas gas =
                new SensorGas("G01", "Laboratorio", archivoGas);

            SensorParticulas particulas =
                new SensorParticulas("P01", "Laboratorio", archivoParticulas);

            // Conectar sensores
            temperatura.conectar();
            gas.conectar();
            particulas.conectar();

            // Obtener lecturas
            System.out.println("Temperatura: " + temperatura.enviarDatos());
            System.out.println("Gas: " + gas.enviarDatos());
            System.out.println("Particulas: " + particulas.enviarDatos());

            // Desconectar sensores
            temperatura.desconectar();
            gas.desconectar();
            particulas.desconectar();

            // Cerrar archivos
            archivoTemp.cerrarArchivo();
            archivoGas.cerrarArchivo();
            archivoParticulas.cerrarArchivo();

        } catch (IOException e) {
            System.out.println("Error al leer los archivos: " + e.getMessage());
        }
    }
}

