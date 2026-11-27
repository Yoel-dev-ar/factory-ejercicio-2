// Main.java
public class Main {
    public static void main(String[] args) {
        String motorConfigurado = "POSTGRESQL"; // Cambiable a "SQLITE"

        CreadorConexionBD creador = resolverCreador(motorConfigurado);
        ServicioDiagnosticoBD servicio = new ServicioDiagnosticoBD(creador);
        servicio.probarConexion("SELECT 1;");
    }

    private static CreadorConexionBD resolverCreador(String motor) {
        if ("SQLITE".equalsIgnoreCase(motor)) {
            return new CreadorConexionSQLite("datos/app_local.db");
        }
        return new CreadorConexionPostgreSQL("localhost", 5432, "admin_db");
    }
}