Ejercicio 2: Creador de Conexiones a Motores de Base de Datos (Patrón Factory Method)
Temática
Administración de Bases de Datos — Selección y creación unificada de conexiones para SQLite y PostgreSQL.

Consigna
Contexto del problema: Un software de administración de bases de datos debe conectarse opcionalmente a diferentes motores (como SQLite o PostgreSQL) dependiendo de los parámetros configurados por el usuario, requiriendo un punto de creación unificado.

Objetivo de aprendizaje: Aplicar el patrón Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos.

Requisitos funcionales:

Proveer una interfaz de conexión genérica que declare métodos para ejecutar consultas de prueba.

Implementar creadores específicos para cada motor de base de datos que devuelvan su respectivo conector configurado.

Restricciones técnicas:

La lógica que decide qué creador instanciar debe estar separada de la lógica de negocio que utiliza la conexión.

Cada creador concreto debe sobrescribir el método de fábrica de la clase base para retornar la conexión adecuada.

Explicación lógica
Interfaz y conectores: ConexionBD unifica las operaciones de conexión, consulta de prueba y cierre, mientras ConexionSQLite y ConexionPostgreSQL encapsulan los parámetros y comportamientos de cada motor.

Fábricas por motor: CreadorConexionBD define crearConexion(), y las subclases CreadorConexionSQLite y CreadorConexionPostgreSQL devuelven la instancia configurada correspondiente.

Separación de responsabilidades: ServicioDiagnosticoBD ejecuta la lógica de prueba usando únicamente CreadorConexionBD y ConexionBD, mientras la selección según configuración queda aislada fuera de él.

Estructura del ejercicio
ConexionBD.java: Interfaz común para conexiones a bases de datos.

ConexionSQLite.java y ConexionPostgreSQL.java: Implementaciones concretas de conexión.

CreadorConexionBD.java: Clase base abstracta con el Factory Method crearConexion().

CreadorConexionSQLite.java y CreadorConexionPostgreSQL.java: Creadores concretos por motor.

ServicioDiagnosticoBD.java: Lógica de diagnóstico que consume el creador abstracto.

Main.java: Resuelve el creador según configuración e invoca el servicio.