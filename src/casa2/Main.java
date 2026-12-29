package casa2;

public class Main {
    public static void main(String[] args) {
        Aplicacion app1 = new Aplicacion("SistemaVentas", "1.0");
        Aplicacion app2 = new Aplicacion("NominaPro", "2.3");
        Aplicacion app3 = new Aplicacion("MonitorLogs", "0.8");

        app1.iniciar();
        app3.iniciar();
        app3.cerrar();

        System.out.println(app1.estado());
        System.out.println(app2.estado());
        System.out.println(app3.estado());
        System.out.println("Total de aplicaciones: " + Aplicacion.getTotalAplicaciones());
    }
}
