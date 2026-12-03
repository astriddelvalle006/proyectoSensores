import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public abstract class ManejarArchivos {

    protected BufferedReader lector;

    public ManejarArchivos(String nombreArchivo) throws IOException {
        lector = new BufferedReader(new FileReader(nombreArchivo));
    }

    public float leerSiguiente() throws IOException {
        String linea = lector.readLine();

        if (linea == null) {
            throw new IOException("No hay más lecturas en el archivo");
        }

        return Float.parseFloat(linea);
    }

    public void cerrarArchivo() throws IOException {
        lector.close();
    }
}