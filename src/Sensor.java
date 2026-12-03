public abstract class Sensor implements Conectable{

    private String id;
    private String ubicacion;
    public boolean estadoConexion;
    private Double ultimaLectura;
    protected ManejarArchivos manejador;
        
    public Sensor(String id, String ubicacion, ManejarArchivos manejador){
        this.id = id;
        this.ubicacion = ubicacion;
        this.manejador = manejador;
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
