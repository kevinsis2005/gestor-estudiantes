public class EstudiantePresencial extends Estudiante {
    private String aula;
    private double costoAdicionalPresencial;

    public EstudiantePresencial(String nombre, int edad, String curso, String aula, double costoAdicionalPresencial) {
        super(nombre, edad, curso, TipoCurso.PRESENCIAL);
        this.aula = aula;
        this.costoAdicionalPresencial = costoAdicionalPresencial;
    }

    public String getAula() {
        return aula;
    }

    public double getCostoAdicionalPresencial() {
        return costoAdicionalPresencial;
    }

    public void mostrarInfo() {
        System.out.println("---- Estudiante Presencial ----");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Curso: " + getCurso());
        System.out.println("Tipo: " + getTipo());
        System.out.println("Aula: " + aula);
        System.out.println("Costo adicional presencial: " + costoAdicionalPresencial);
    }

    public double calcularCosto(double costoBase) {
        return super.calcularCosto(costoBase) + costoAdicionalPresencial;
    }

    public double calcularCosto(double costoBase, double porcentajeBeca) {
        double costoConBeca = super.calcularCosto(costoBase, porcentajeBeca);
        return costoConBeca + costoAdicionalPresencial;
    }
}
