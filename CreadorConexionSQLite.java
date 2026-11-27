public class CreadorConexionSQLite extends CreadorConexionBD {
    private final String rutaArchivo;

    public CreadorConexionSQLite(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public ConexionBD crearConexion() {
        return new ConexionSQLite(rutaArchivo);
    }
}