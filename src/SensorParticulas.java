import java.io.IOException;

public class SensorParticulas extends Sensor{
public SensorParticulas(String id, String ubicacion,  ManejarArchivos manejador){
        super(id, ubicacion, manejador);
    }
    
@Override 
    protected void validarLectura(double valor){
    if(valor < 0){
        throw new IllegalArgumentException(
            "La cantidad de particulas no puede ser negativa"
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

        System.out.println("Lectura de particulas enviada: " + valor);
        return valor;

    } catch (IOException e) {
        throw new RuntimeException("Error al leer el archivo", e);
    }
}


    }
