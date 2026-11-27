public class ConexionPostgreSQL implements ConexionBD {
    private final String host;
    private final int puerto;
    private final String baseDatos;

    public ConexionPostgreSQL(String host, int puerto, String baseDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
    }

    @Override
    public void conectar() {
        System.out.println("[PostgreSQL] Conectando a " + host + ":" + puerto + "/" + baseDatos);
    }

    @Override
    public void ejecutarConsultaPrueba(String sql) {
        System.out.println("[PostgreSQL] Ejecutando consulta de prueba: " + sql);
    }

    @Override
    public void desconectar() {
        System.out.println("[PostgreSQL] Desconectando del servidor.");
    }
}