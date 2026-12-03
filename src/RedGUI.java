
import java.util.ArrayList;
import java.util.List;

public class RedGUI {

    private List<Sensor> sensores;

    public RedGUI() {
        sensores = new ArrayList<>();
    }

    public void agregarSensor(Sensor sensor) {
        sensores.add(sensor);
        System.out.println("Sensor agregado correctamente");
    }

    public boolean eliminarSensor(String id) {
        Sensor sensor = buscarSensor(id);

        if (sensor != null) {
            sensores.remove(sensor);
            System.out.println("Sensor eliminado correctamente");
            return true;
        }

        return false;
    }

    public Sensor buscarSensor(String id) {
        for (Sensor sensor : sensores) {
            if (sensor.getId().equals(id)) {
                return sensor;
            }
        }

        return null;
    }

    public void mostrarSensores() {
        for (Sensor sensor : sensores) {
            System.out.println(
                "ID: " + sensor.getId()
                + " | Ubicacion: " + sensor.getUbicacion()
                + " | Conectado: " + sensor.isConectado()
            );
        }
    }

    public void mostrarLecturas() {
        for (Sensor sensor : sensores) {
            System.out.println(
                "Sensor: " + sensor.getId()
                + " | Ultima lectura: " + sensor.ultimaLectura()
            );
        }
    }
}
