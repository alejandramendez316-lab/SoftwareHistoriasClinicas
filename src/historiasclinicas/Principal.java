package historiasclinicas;

import historiasclinicas.dao.PacienteDAO;
import historiasclinicas.modelo.Paciente;
import java.util.Scanner;
import java.time.LocalDate;
import java.sql.SQLException;

public class Principal {

    private static final Scanner teclado = new Scanner(System.in);
    private static final PacienteDAO dao = new PacienteDAO();

    public static void main(String[] args) {

        String opcion;

        do {
            System.out.println("\n================================");
            System.out.println(" SISTEMA DE HISTORIAS CLINICAS");
            System.out.println("     GESTION DE PACIENTES");
            System.out.println("================================");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Consultar pacientes");
            System.out.println("3. Actualizar paciente");
            System.out.println("4. Eliminar paciente");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextLine();

            try {
                switch (opcion) {
                    case "1":
                        registrar();
                        break;
                    case "2":
                        consultar();
                        break;
                    case "3":
                        actualizar();
                        break;
                    case "4":
                        eliminar();
                        break;
                    case "5":
                        System.out.println("Programa finalizado.");
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: "
                        + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Datos no validos: "
                        + e.getMessage());
            }

        } while (!opcion.equals("5"));

        teclado.close();
    }

    private static Paciente solicitarDatos() {

        Paciente paciente = new Paciente();

        System.out.print("Tipo de documento: ");
        paciente.setTipoDocumento(teclado.nextLine());

        System.out.print("Numero de documento: ");
        paciente.setNumeroDocumento(teclado.nextLine());

        System.out.print("Nombres: ");
        paciente.setNombres(teclado.nextLine());

        System.out.print("Apellidos: ");
        paciente.setApellidos(teclado.nextLine());

        System.out.print("Fecha de nacimiento (AAAA-MM-DD): ");
        paciente.setFechaNacimiento(
                LocalDate.parse(teclado.nextLine()));

        System.out.print("Sexo: ");
        paciente.setSexo(teclado.nextLine());

        System.out.print("Telefono: ");
        paciente.setTelefono(teclado.nextLine());

        System.out.print("Correo: ");
        paciente.setCorreo(teclado.nextLine());

        System.out.print("Direccion: ");
        paciente.setDireccion(teclado.nextLine());

        return paciente;
    }

    private static void registrar() throws SQLException {

        Paciente paciente = solicitarDatos();

        if (dao.registrar(paciente)) {
            System.out.println("Paciente registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar el paciente.");
        }
    }

    private static void consultar() throws SQLException {

        System.out.println("\nLISTADO DE PACIENTES");

        for (Paciente paciente : dao.listar()) {
            System.out.println("----------------------------");
            System.out.println("ID: " + paciente.getIdPaciente());
            System.out.println("Documento: "
                    + paciente.getNumeroDocumento());
            System.out.println("Nombre: "
                    + paciente.getNombres() + " "
                    + paciente.getApellidos());
            System.out.println("Telefono: "
                    + paciente.getTelefono());
            System.out.println("Correo: "
                    + paciente.getCorreo());
        }
    }

    private static void actualizar() throws SQLException {

        System.out.print("ID del paciente a actualizar: ");
        int id = Integer.parseInt(teclado.nextLine());

        Paciente paciente = solicitarDatos();
        paciente.setIdPaciente(id);

        if (dao.actualizar(paciente)) {
            System.out.println("Paciente actualizado correctamente.");
        } else {
            System.out.println("No se encontro el paciente.");
        }
    }

    private static void eliminar() throws SQLException {

        System.out.print("ID del paciente a eliminar: ");
        int id = Integer.parseInt(teclado.nextLine());

        System.out.print("Confirma la eliminacion (S/N): ");
        String confirmacion = teclado.nextLine();

        if (confirmacion.equalsIgnoreCase("S")) {
            if (dao.eliminar(id)) {
                System.out.println("Paciente eliminado correctamente.");
            } else {
                System.out.println("No se encontro el paciente.");
            }
        } else {
            System.out.println("Eliminacion cancelada.");
        }
    }
}
