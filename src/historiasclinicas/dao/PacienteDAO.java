package historiasclinicas.dao;

import historiasclinicas.conexion.ConexionBD;
import historiasclinicas.modelo.Paciente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    // CREATE: Registrar paciente
    public boolean registrar(Paciente paciente) throws SQLException {

        String sql = "INSERT INTO pacientes "
                + "(tipo_documento, numero_documento, nombres, "
                + "apellidos, fecha_nacimiento, sexo, telefono, "
                + "correo, direccion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            asignarDatos(ps, paciente);

            return ps.executeUpdate() > 0;
        }
    }

    // READ: Consultar pacientes
    public List<Paciente> listar() throws SQLException {

        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT * FROM pacientes";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Paciente paciente = new Paciente();

                paciente.setIdPaciente(rs.getInt("id_paciente"));
                paciente.setTipoDocumento(rs.getString("tipo_documento"));
                paciente.setNumeroDocumento(rs.getString("numero_documento"));
                paciente.setNombres(rs.getString("nombres"));
                paciente.setApellidos(rs.getString("apellidos"));
                paciente.setFechaNacimiento(
                        rs.getDate("fecha_nacimiento").toLocalDate());
                paciente.setSexo(rs.getString("sexo"));
                paciente.setTelefono(rs.getString("telefono"));
                paciente.setCorreo(rs.getString("correo"));
                paciente.setDireccion(rs.getString("direccion"));

                pacientes.add(paciente);
            }
        }

        return pacientes;
    }

    // UPDATE: Actualizar paciente
    public boolean actualizar(Paciente paciente) throws SQLException {

        String sql = "UPDATE pacientes SET tipo_documento=?, "
                + "numero_documento=?, nombres=?, apellidos=?, "
                + "fecha_nacimiento=?, sexo=?, telefono=?, "
                + "correo=?, direccion=? WHERE id_paciente=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            asignarDatos(ps, paciente);
            ps.setInt(10, paciente.getIdPaciente());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: Eliminar paciente
    public boolean eliminar(int idPaciente) throws SQLException {

        String sql = "DELETE FROM pacientes WHERE id_paciente=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPaciente);

            return ps.executeUpdate() > 0;
        }
    }

    // Asignar parametros de registro y actualizacion
    private void asignarDatos(PreparedStatement ps, Paciente paciente)
            throws SQLException {

        ps.setString(1, paciente.getTipoDocumento());
        ps.setString(2, paciente.getNumeroDocumento());
        ps.setString(3, paciente.getNombres());
        ps.setString(4, paciente.getApellidos());
        ps.setDate(5, Date.valueOf(paciente.getFechaNacimiento()));
        ps.setString(6, paciente.getSexo());
        ps.setString(7, paciente.getTelefono());
        ps.setString(8, paciente.getCorreo());
        ps.setString(9, paciente.getDireccion());
    }
}
