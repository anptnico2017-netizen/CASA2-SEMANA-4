package casa2;

public class Aplicacion {
    private int id;
    private String nombre;
    private String version;
    private boolean ejecutando;
    private static int totalAplicaciones = 0;

    public Aplicacion(String nombre, String version) {
        this.id = ++totalAplicaciones;
        this.nombre = nombre;
        this.version = version;
        this.ejecutando = false;
    }

    public void iniciar() {
        ejecutando = true;
    }

    public void cerrar() {
        ejecutando = false;
    }

    public static int getTotalAplicaciones() {
        return totalAplicaciones;
    }

    public String estado() {
        return "App(" + id + ") " + nombre + " v" + version + " -> " + (ejecutando ? "ejecutando" : "detenida");
    }
}
