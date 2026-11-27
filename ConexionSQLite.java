public class ConexionSQLite implements ConexionBD {
    private final String rutaArchivo;

    public ConexionSQLite(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void conectar() {
        System.out.println("[SQLite] Abriendo conexión local al archivo: " + rutaArchivo);
    }

    @Override
    public void ejecutarConsultaPrueba(String sql) {
        System.out.println("[SQLite] Ejecutando consulta de prueba: " + sql);
    }

    @Override
    public void desconectar() {
        System.out.println("[SQLite] Cerrando conexión local.");
    }
}