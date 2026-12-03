import java.io.IOException;

public class SensorGas extends Sensor{
    public SensorGas(String id, String ubicacion, ManejarArchivos manejador){
        super(id, ubicacion, manejador);
    }

@Override
protected void validarLectura(double valor){
    if(valor < 0){
        throw new IllegalArgumentException(
            "La lectura de gas no puede ser negativa"
        );

        }

           
    }

@Override
public float enviarDatos() {
    if (!estadoConexion) {
        throw new IllegalStateException("No existe una conexion");
    }

    try {
        float valor = manejador.leerSiguiente();
        procesarLectura(valor);

        System.out.println("Lectura de gas enviada: " + valor +"ppm");
        return valor;

    } catch (IOException e) {
        throw new RuntimeException("Error al leer el archivo", e);
    }
}

}