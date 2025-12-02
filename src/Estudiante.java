public class Estudiante {
    private int id;
    private String nombre;
    private int edad;
    private String curso;
    private TipoCurso tipo;

    public Estudiante(String nombre, int edad, String curso, TipoCurso tipo) {
        this.nombre = nombre;
        this.edad = edad;
        this.curso = curso;
        this.tipo = tipo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCurso() {
        return curso;
    }

    public TipoCurso getTipo() {
        return tipo;
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Curso: " + curso);
        System.out.println("Tipo: " + tipo);
    }

    public double calcularCosto(double costoBase) {
        return costoBase;
    }

    public double calcularCosto(double costoBase, double porcentajeBeca) {
        double descuento = costoBase * (porcentajeBeca / 100.0);
        return costoBase - descuento;
    }
}
