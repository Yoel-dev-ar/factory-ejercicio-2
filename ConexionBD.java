public interface ConexionBD {
    void conectar();
    void ejecutarConsultaPrueba(String sql);
    void desconectar();
}