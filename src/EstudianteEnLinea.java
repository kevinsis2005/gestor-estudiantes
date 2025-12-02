public class EstudianteEnLinea extends Estudiante {
    private String plataforma;
    private double costoDescuentoOnline;

    public EstudianteEnLinea(String nombre, int edad, String curso, String plataforma, double costoDescuentoOnline) {
        super(nombre, edad, curso, TipoCurso.EN_LINEA);
        this.plataforma = plataforma;
        this.costoDescuentoOnline = costoDescuentoOnline;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public double getCostoDescuentoOnline() {
        return costoDescuentoOnline;
    }

    public void mostrarInfo() {
        System.out.println("---- Estudiante En Línea ----");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Curso: " + getCurso());
        System.out.println("Tipo: " + getTipo());
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Costo descuento online: " + costoDescuentoOnline);
    }

    public double calcularCosto(double costoBase) {
        return super.calcularCosto(costoBase) - costoDescuentoOnline;
    }

    public double calcularCosto(double costoBase, double porcentajeBeca) {
        double costoConBeca = super.calcularCosto(costoBase, porcentajeBeca);
        return costoConBeca - costoDescuentoOnline;
    }
}
