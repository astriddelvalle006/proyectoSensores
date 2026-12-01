public class SensorTemperatura extends Sensor{
public SensorTemperatura(String id, String ubicacion){
        super(id, ubicacion);
    }

@Override 
    protected void validarLectura(double valor){
    if(valor < -273.15){
        throw new IllegalArgumentsException(
            "La temperatura no puede ser inferior al cero"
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