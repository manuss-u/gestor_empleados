package gestorempleados;

import java.sql.*;
import java.util.ArrayList;

public class EmpleadoDAO {

    Conexion conn = new Conexion();
    Connection con;

    public ArrayList<Empleado> listar() {

        ArrayList<Empleado> lista = new ArrayList<>();

        try {
            con = conn.conectar();

            PreparedStatement ps = con.prepareStatement("SELECT * FROM empleados");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Empleado e = new Empleado(
                        rs.getInt("idempleado"),
                        rs.getString("apellido"),
                        rs.getString("nombre"),
                        rs.getString("direccion"),
                        rs.getString("email")
                );

                lista.add(e);
            }

        } catch (SQLException e) {
            System.out.println("Error listando: " + e.getMessage());
        }

        return lista;
    }

    public boolean agregar(Empleado e) {
        try {
            con = conn.conectar();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO empleados(idempleado, apellido, nombre, direccion, email) VALUES (?,?,?,?,?)"
            );

            ps.setInt(1, e.getIdempleado());
            ps.setString(2, e.getApellido());
            ps.setString(3, e.getNombre());
            ps.setString(4, e.getDireccion());
            ps.setString(5, e.getEmail());

            ps.execute();
            return true;

        } catch (SQLException ex) {
            System.out.println("Error agregando: " + ex.getMessage());
            return false;
        }
    }

    public boolean actualizar(Empleado e) {
        try {
            con = conn.conectar();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE empleados SET apellido=?, nombre=?, direccion=?, email=? WHERE idempleado=?"
            );

            ps.setString(1, e.getApellido());
            ps.setString(2, e.getNombre());
            ps.setString(3, e.getDireccion());
            ps.setString(4, e.getEmail());
            ps.setInt(5, e.getIdempleado());

            ps.execute();
            return true;

        } catch (SQLException ex) {
            System.out.println("Error actualizando: " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        try {
            con = conn.conectar();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM empleados WHERE idempleado=?"
            );

            ps.setInt(1, id);

            ps.execute();
            return true;

        } catch (SQLException ex) {
            System.out.println("Error eliminando: " + ex.getMessage());
            return false;
        }
    }
}
