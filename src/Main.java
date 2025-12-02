import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        EstudianteDB estudianteDB = new EstudianteDB();
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Listar estudiantes");
            System.out.println("3. Buscar estudiantes por tipo");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            String opcionSeleccionada = scanner.nextLine();

            switch (opcionSeleccionada) {
                case "1":
                    registrarEstudiante(estudianteDB, scanner);
                    break;
                case "2":
                    listarEstudiantes(estudianteDB);
                    break;
                case "3":
                    buscarEstudiantesPorTipo(estudianteDB, scanner);
                    break;
                case "4":
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }

        scanner.close();
        System.out.println("Adiós!");
    }

    private static void registrarEstudiante(EstudianteDB estudianteDB, Scanner scanner) {
        try {
            System.out.print("Nombre: ");
            String nombreEstudiante = scanner.nextLine();

            System.out.print("Edad: ");
            int edadEstudiante = Integer.parseInt(scanner.nextLine());

            System.out.print("Curso: ");
            String nombreCurso = scanner.nextLine();

            System.out.println("Tipo de curso:");
            System.out.println("1. Presencial");
            System.out.println("2. En línea");
            System.out.print("Elige una opción: ");
            String opcionTipo = scanner.nextLine();

            TipoCurso tipoCurso;
            if (opcionTipo.equals("1")) {
                tipoCurso = TipoCurso.PRESENCIAL;
            } else if (opcionTipo.equals("2")) {
                tipoCurso = TipoCurso.EN_LINEA;
            } else {
                System.out.println("Opción inválida.");
                return;
            }

            if (tipoCurso == TipoCurso.PRESENCIAL) {
                System.out.print("Aula: ");
                String nombreAula = scanner.nextLine();

                System.out.print("Costo adicional presencial: ");
                double costoAdicional = Double.parseDouble(scanner.nextLine());

                EstudiantePresencial estudiantePresencial = new EstudiantePresencial(
                        nombreEstudiante, edadEstudiante, nombreCurso, nombreAula, costoAdicional
                );
                if (estudianteDB.insertarEstudiante(estudiantePresencial)) {
                    System.out.println("Estudiante presencial registrado.");
                } else {
                    System.out.println("Error al registrar.");
                }

            } else if (tipoCurso == TipoCurso.EN_LINEA) {
                System.out.print("Plataforma: ");
                String nombrePlataforma = scanner.nextLine();

                System.out.print("Costo descuento online: ");
                double costoDescuento = Double.parseDouble(scanner.nextLine());

                EstudianteEnLinea estudianteEnLinea = new EstudianteEnLinea(
                        nombreEstudiante, edadEstudiante, nombreCurso, nombrePlataforma, costoDescuento
                );
                if (estudianteDB.insertarEstudiante(estudianteEnLinea)) {
                    System.out.println("Estudiante en línea registrado.");
                } else {
                    System.out.println("Error al registrar.");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: entrada numérica inválida.");
        }
    }

    private static void listarEstudiantes(EstudianteDB estudianteDB) {
        List<Estudiante> listaEstudiantes = estudianteDB.obtenerTodos();
        if (listaEstudiantes.isEmpty()) {
            System.out.println("No hay estudiantes.");
        } else {
            for (Estudiante estudiante : listaEstudiantes) {
                estudiante.mostrarInfo();
                System.out.println("----------------");
            }
        }
    }

    private static void buscarEstudiantesPorTipo(EstudianteDB estudianteDB, Scanner scanner) {
        System.out.println("Tipo a buscar:");
        System.out.println("1. Presencial");
        System.out.println("2. En línea");
        System.out.print("Elige una opción: ");
        String opcionTipo = scanner.nextLine();

        TipoCurso tipoCurso;
        if (opcionTipo.equals("1")) {
            tipoCurso = TipoCurso.PRESENCIAL;
        } else if (opcionTipo.equals("2")) {
            tipoCurso = TipoCurso.EN_LINEA;
        } else {
            System.out.println("Opción inválida.");
            return;
        }

        List<Estudiante> listaFiltrada = estudianteDB.buscarPorTipo(tipoCurso);
        if (listaFiltrada.isEmpty()) {
            System.out.println("No se encontraron estudiantes.");
        } else {
            for (Estudiante estudiante : listaFiltrada) {
                estudiante.mostrarInfo();
                System.out.println("----------------");
            }
        }
    }
}
