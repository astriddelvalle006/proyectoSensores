import java.io.IOException;

public class SensorTemperatura extends Sensor{
public SensorTemperatura(String id, String ubicacion, ManejarArchivos manejador){
        super(id, ubicacion, manejador);
    }

@Override 
    protected void validarLectura(double valor){
    if(valor < -273.15){
        throw new IllegalArgumentException(
            "La temperatura no puede ser inferior al cero"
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

        System.out.println("Temperatura enviada: " + valor);
        return valor;

    } catch (IOException e) {
        throw new RuntimeException("Error al leer el archivo", e);
    }
}

}