public abstract class Sensor implements Conectado{

    private String id;
    private String ubicacion;
    private boolean estadoConexion;
    private Double ultimaLectura;
        
    public Sensor(String id, String ubicacion){
        this.id = id;
        this.ubicacion = ubicacion;
        this.estadoConexion = false;
        this.ultimaLectura = 0.0;     

    } 

@Override
public void conectar(){
    estadoConexion = true;
    System.out.println("El sensor esta conectado");
}

@Override 
public void desconectar(){
estadoConexion = false;
System.out.println("El sensor esta desconectado");
}

@Override
public double enviarDatos(){
if(estadoConexion){
    System.out.println("Datos enviados correctamente");
} else{
    throw new IllegalStateException("No existe una conexion");
} 
 }

public String getId(){
 return id;
}

public String getUbicacion(){
    return ubicacion;
}

public boolean isConectado(){
    return estadoConexion;
}

public double ultimaLectura(){
    return ultimaLectura;
}

public void procesarLectura(double valor){
    validarLectura(valor);
    ultimaLectura = valor;
}

protected abstract void validarLectura(double valor);

}
