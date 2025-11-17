package conexion;

import java.lang.ref.PhantomReference;
import java.sql.*;
import java.util.Scanner;

public class Libro {
    private final Scanner scanner = new Scanner(System.in);
    // URL de conexión JDBC a la base de datos MySQL (host, puerto y nombre de la base de datos)
    private final String url = "jdbc:mysql://127.0.0.1:3306/TechSolutions";
    // Usuario de la base de datos
    private final String user = "root";
    // Contraseña de la base de datos
    private final String password = "1234";

    // Insertar empleados asumiendo que 'id' es AUTO_INCREMENT en la tabla
    public void InsertarLibros() {
        String sql = "INSERT INTO libro (nombre_libro, descripcion, id_genero) VALUES (?, ?, ?)";

        try (Connection conexion = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conexion.prepareStatement(sql)) {


            System.out.print("Introduce el nombre del libro: ");
            String nombreLibro = scanner.nextLine();
            System.out.print("Introduce la descripcion: ");
            String descripcion = scanner.nextLine();

            System.out.print("Introduce la id_genero: ");
            int idgenero = scanner.nextInt();
            scanner.nextLine();

            pstmt.setString(1, nombreLibro);
            pstmt.setString(2, descripcion);
            pstmt.setInt(3, idgenero);

            int filasInsertadas = pstmt.executeUpdate();
            System.out.println("Filas insertadas: " + filasInsertadas);

        } catch (SQLException e) {
            System.err.println("Error SQL en InsertarEmpleados: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void MostrarLibros() {
        String sql = "SELECT * FROM libro";

        try (Connection conexion = DriverManager.getConnection(url, user, password)) {
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("LOS LIBROS");

            while (rs.next()) {
                System.out.printf("ID_Libro: %d |id_genero: %d| Nombre: %s | Descripcion: %s",
                        rs.getInt("id_libro"),
                        rs.getInt("id_genero"),
                        rs.getString("nombre_libro"),
                        rs.getString("descripcion"));

            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public void ActualizarLibro() {
        String sql = "UPDATE libro SET nombre_libro = ?, descripcion = ? WHERE id_libro = ?";

        try (Connection conexion = DriverManager.getConnection(url, user, password);
             PreparedStatement pst = conexion.prepareStatement(sql)) {

            System.out.print("Ingrese id del libro: ");
            int idLibro = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingrese el nombre del libro para actualizar: ");
            String nombre = scanner.nextLine();

            System.out.println("Ingrese el descripcion del libro para actualizar: ");
            String nuevaDescripdion = scanner.nextLine();

            pst.setInt(1, idLibro);
            pst.setString(2, nombre);
            pst.setString(3, nuevaDescripdion);

            System.out.println("Actualizado correctamente");

            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();

        }


    }


    public void EliminarLibro() {

        String sql = "DELETE FROM libro WHERE id_libro = ?";

        try (Connection conexion = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            System.out.println("Introduce el id del libro a eliminar:");
            int idEliminar = scanner.nextInt();
            scanner.nextLine();


            ps.setInt(1, idEliminar);

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


