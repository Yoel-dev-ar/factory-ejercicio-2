public class ServicioDiagnosticoBD {
    private final CreadorConexionBD creador;

    public ServicioDiagnosticoBD(CreadorConexionBD creador) {
        this.creador = creador;
    }

    public void probarConexion(String consulta) {
        ConexionBD conexion = creador.crearConexion();
        conexion.conectar();
        conexion.ejecutarConsultaPrueba(consulta);
        conexion.desconectar();
    }
}