public class SensorGas extends Sensor{
    public SensorGas(String id, String ubicacion){
        super(id, ubicacion);
    }

@Override
protected void validarLectura(double valor){
    if(valor < 0){
        throw new IllegalArgumentsException(
            "La lectura de gas no puede ser negativa"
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