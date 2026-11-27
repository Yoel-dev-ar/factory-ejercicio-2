public class CreadorConexionPostgreSQL extends CreadorConexionBD {
    private final String host;
    private final int puerto;
    private final String baseDatos;

    public CreadorConexionPostgreSQL(String host, int puerto, String baseDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
    }

    @Override
    public ConexionBD crearConexion() {
        return new ConexionPostgreSQL(host, puerto, baseDatos);
    }
}