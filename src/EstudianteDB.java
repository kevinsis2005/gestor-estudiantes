import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class EstudianteDB {
    private String url;
    private String usuario;
    private String contraseña;

    public EstudianteDB() {
        Properties propiedades = new Properties();
        try (InputStream input = new FileInputStream("resources/db.properties")) {
            propiedades.load(input);
            url = propiedades.getProperty("db.url");
            usuario = propiedades.getProperty("db.user");
            contraseña = propiedades.getProperty("db.password");
        } catch (Exception e) {
            System.err.println("Error al leer db.properties");
            e.printStackTrace();
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("No se encontró el driver JDBC: " + e.getMessage());
        }
    }

    public boolean insertarEstudiante(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes "
                + "(nombre, edad, curso, tipo_curso, aula, costo_adicional_presencial, plataforma, costo_descuento_online) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
             PreparedStatement preparedStatement = conexion.prepareStatement(sql)) {

            preparedStatement.setString(1, estudiante.getNombre());
            preparedStatement.setInt(2, estudiante.getEdad());
            preparedStatement.setString(3, estudiante.getCurso());
            preparedStatement.setString(4, estudiante.getTipo().toString());

            if (estudiante instanceof EstudiantePresencial) {
                EstudiantePresencial estudiantePresencial = (EstudiantePresencial) estudiante;
                preparedStatement.setString(5, estudiantePresencial.getAula());
                preparedStatement.setDouble(6, estudiantePresencial.getCostoAdicionalPresencial());
                preparedStatement.setNull(7, Types.VARCHAR);
                preparedStatement.setNull(8, Types.DOUBLE);
            } else if (estudiante instanceof EstudianteEnLinea) {
                EstudianteEnLinea estudianteEnLinea = (EstudianteEnLinea) estudiante;
                preparedStatement.setNull(5, Types.VARCHAR);
                preparedStatement.setNull(6, Types.DOUBLE);
                preparedStatement.setString(7, estudianteEnLinea.getPlataforma());
                preparedStatement.setDouble(8, estudianteEnLinea.getCostoDescuentoOnline());
            } else {
                preparedStatement.setNull(5, Types.VARCHAR);
                preparedStatement.setNull(6, Types.DOUBLE);
                preparedStatement.setNull(7, Types.VARCHAR);
                preparedStatement.setNull(8, Types.DOUBLE);
            }

            int filasInsertadas = preparedStatement.executeUpdate();
            return filasInsertadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar estudiante");
            e.printStackTrace();
            return false;
        }
    }

    public List<Estudiante> obtenerTodos() {
        List<Estudiante> listaEstudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
             PreparedStatement preparedStatement = conexion.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Estudiante estudiante = leerEstudiante(resultSet);
                listaEstudiantes.add(estudiante);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener estudiantes");
            e.printStackTrace();
        }

        return listaEstudiantes;
    }

    public List<Estudiante> buscarPorTipo(TipoCurso tipoCurso) {
        List<Estudiante> listaFiltrada = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes WHERE tipo_curso = ?";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
             PreparedStatement preparedStatement = conexion.prepareStatement(sql)) {

            preparedStatement.setString(1, tipoCurso.toString());
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Estudiante estudiante = leerEstudiante(resultSet);
                    listaFiltrada.add(estudiante);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar estudiantes por tipo");
            e.printStackTrace();
        }

        return listaFiltrada;
    }

    private Estudiante leerEstudiante(ResultSet resultSet) throws SQLException {
        String nombre = resultSet.getString("nombre");
        int edad = resultSet.getInt("edad");
        String curso = resultSet.getString("curso");
        String tipoCursoStr = resultSet.getString("tipo_curso");
        TipoCurso tipoCurso = TipoCurso.valueOf(tipoCursoStr);

        if (tipoCurso == TipoCurso.PRESENCIAL) {
            String aula = resultSet.getString("aula");
            double costoAdicional = resultSet.getDouble("costo_adicional_presencial");
            return new EstudiantePresencial(nombre, edad, curso, aula, costoAdicional);
        } else if (tipoCurso == TipoCurso.EN_LINEA) {
            String plataforma = resultSet.getString("plataforma");
            double costoDescuento = resultSet.getDouble("costo_descuento_online");
            return new EstudianteEnLinea(nombre, edad, curso, plataforma, costoDescuento);
        } else {
            return new Estudiante(nombre, edad, curso, tipoCurso);
        }
    }
}
