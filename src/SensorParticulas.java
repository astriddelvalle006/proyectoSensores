public class SensorParticulas extends Sensor{
public SensorParticulas(String id, String ubicacion){
        super(id, ubicacion);
    }
//este es un comentario de prueba 
@Override 
    protected void validarLectura(double valor){
    if(valor < 0){
        throw new IllegalArgumentsException(
            "La cantidad de particulas no puede ser negativa"
        );
        }
    }

@Override
public double enviarDatos(){
if(estadoConexion){
    System.out.println("Datos enviados correctamente");
} else{
    throw new IllegalStateException("No existe una conexion");
} 
 }







    }
